import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * Sistem rekomendasi pengambilan mata kuliah.
 * Penggunaan: java Main matakuliah.csv prasyarat.csv mhs_xx.txt
 */
public class Main {

    // MK semester di atas batas ini (CAP, PKL, SKR) tidak punya prasyarat di
    // prasyarat.csv sehingga tidak direkomendasikan. Ubah ke 8 jika ingin ditampilkan.
    private static final int SEMESTER_MAKS = 5;

    public static void main(String[] args) {
        String fileMk = "data/matakuliah.csv";
        String filePrasyarat = "data/prasyarat.csv";
        String fileMhs = "data/mhs_01.txt";
        if (args.length >= 3) {
            fileMk = args[0];
            filePrasyarat = args[1];
            fileMhs = args[2];
        }

        try {
            GrafPrasyarat graf = bacaMatakuliah(fileMk);
            bacaPrasyarat(filePrasyarat, graf);
            Mahasiswa mhs = bacaMahasiswa(fileMhs);
            rekomendasi(graf, mhs);
        } catch (IOException e) {
            System.out.println("Gagal membaca berkas: " + e.getMessage());
        }
    }

    // ---------- Membaca berkas ----------

    private static GrafPrasyarat bacaMatakuliah(String path) throws IOException {
        GrafPrasyarat graf = new GrafPrasyarat();
        BufferedReader br = new BufferedReader(new FileReader(path));
        br.readLine(); // lewati header
        String baris = br.readLine();
        while (baris != null) {
            baris = baris.trim();
            if (!baris.isEmpty()) {
                String[] f = baris.split(";");
                graf.tambahMk(new Matakuliah(f[0].trim(), f[1].trim(),
                        Integer.parseInt(f[2].trim()), Integer.parseInt(f[3].trim()), f[4].trim()));
            }
            baris = br.readLine();
        }
        br.close();
        return graf;
    }

    private static void bacaPrasyarat(String path, GrafPrasyarat graf) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(path));
        br.readLine(); // lewati header
        String baris = br.readLine();
        while (baris != null) {
            baris = baris.trim();
            if (!baris.isEmpty()) {
                String[] f = baris.split(";");
                if (!graf.tambahPrasyarat(f[0].trim(), f[1].trim())) {
                    System.out.println("Peringatan: kode tidak dikenal: " + baris);
                }
            }
            baris = br.readLine();
        }
        br.close();
    }

    private static Mahasiswa bacaMahasiswa(String path) throws IOException {
        Mahasiswa mhs = new Mahasiswa();
        BufferedReader br = new BufferedReader(new FileReader(path));
        String baris = br.readLine();
        while (baris != null) {
            baris = baris.trim();
            if (baris.startsWith("semester_berikutnya=")) {
                mhs.semesterBerikutnya = baris.substring(baris.indexOf('=') + 1).trim();
            } else if (baris.startsWith("lulus=")) {
                String[] kode = baris.substring(baris.indexOf('=') + 1).split(",");
                for (int i = 0; i < kode.length; i++) {
                    if (!kode[i].trim().isEmpty()) {
                        mhs.tambahLulus(kode[i].trim());
                    }
                }
            }
            baris = br.readLine();
        }
        br.close();
        return mhs;
    }

    // ---------- Logika rekomendasi ----------

    private static void rekomendasi(GrafPrasyarat graf, Mahasiswa mhs) {
        int n = graf.jumlahMk();
        boolean[] lulus = new boolean[n];
        for (int i = 0; i < mhs.jumlahLulus; i++) {
            int idx = graf.indeksDari(mhs.kodeLulus[i]);
            if (idx < 0) {
                System.out.println("Peringatan: kode MK lulus tidak dikenal: " + mhs.kodeLulus[i]);
            } else {
                lulus[idx] = true;
            }
        }

        DaftarInt bisa = new DaftarInt();
        DaftarInt belum = new DaftarInt();
        for (int i = 0; i < n; i++) {
            Matakuliah mk = graf.mk(i);
            if (lulus[i] || mk.semester > SEMESTER_MAKS || !mk.ditawarkan(mhs.semesterBerikutnya)) {
                continue; // sudah lulus atau tidak ditawarkan
            }
            if (prasyaratTerpenuhi(graf, i, lulus)) {
                bisa.tambah(i);
            } else {
                belum.tambah(i);
            }
        }

        System.out.println("Semester berikutnya: " + mhs.semesterBerikutnya);
        System.out.println();
        System.out.println("Daftar MK yang bisa diambil:");
        int totalSks = 0;
        for (int k = 0; k < bisa.ukuran(); k++) {
            Matakuliah mk = graf.mk(bisa.ambil(k));
            System.out.println((k + 1) + ". " + mk.kode + " " + mk.nama + " " + mk.sks + " SKS");
            totalSks = totalSks + mk.sks;
        }
        System.out.println("Total: " + totalSks + " SKS");
        System.out.println();
        System.out.println("Daftar MK yang belum bisa diambil semester depan:");
        for (int k = 0; k < belum.ukuran(); k++) {
            int i = belum.ambil(k);
            DaftarInt kurang = graf.prasyaratBelumLulus(i, lulus);
            System.out.print(graf.mk(i).kode + ": belum lulus ");
            for (int j = 0; j < kurang.ukuran(); j++) {
                if (j > 0) {
                    System.out.print(", ");
                }
                System.out.print(graf.mk(kurang.ambil(j)).kode);
            }
            System.out.println();
        }
    }

    private static boolean prasyaratTerpenuhi(GrafPrasyarat graf, int i, boolean[] lulus) {
        for (int k = 0; k < graf.jumlahPrasyarat(i); k++) {
            if (!lulus[graf.prasyaratKe(i, k)]) {
                return false;
            }
        }
        return true;
    }
}
