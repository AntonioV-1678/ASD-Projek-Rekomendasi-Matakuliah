/**
 * Graf berarah buatan sendiri untuk peta prasyarat (adjacency list).
 * Simpul = mata kuliah. Tiap simpul menyimpan daftar prasyaratnya.
 * TabelHash dipakai untuk mengubah kode MK menjadi nomor simpul.
 */
public class GrafPrasyarat {
    private Matakuliah[] daftarMk = new Matakuliah[100];
    private DaftarInt[] prasyarat = new DaftarInt[100];
    private int jumlah = 0;
    private TabelHash indeksKode = new TabelHash();

    public int jumlahMk() {
        return jumlah;
    }

    public void tambahMk(Matakuliah mk) {
        daftarMk[jumlah] = mk;
        prasyarat[jumlah] = new DaftarInt();
        indeksKode.taruh(mk.kode, jumlah);
        jumlah++;
    }

    /** Nomor simpul dari kode MK, atau -1 jika tidak dikenal. */
    public int indeksDari(String kode) {
        return indeksKode.ambil(kode);
    }

    public Matakuliah mk(int i) {
        return daftarMk[i];
    }

    /** Menambah sisi dari prasyarat ke MK. Mengembalikan false jika kode tidak dikenal. */
    public boolean tambahPrasyarat(String kodePrasyarat, String kodeMk) {
        int dari = indeksDari(kodePrasyarat);
        int ke = indeksDari(kodeMk);
        if (dari < 0 || ke < 0) {
            return false;
        }
        prasyarat[ke].tambah(dari);
        return true;
    }

    public int jumlahPrasyarat(int i) {
        return prasyarat[i].ukuran();
    }

    public int prasyaratKe(int i, int k) {
        return prasyarat[i].ambil(k);
    }

    /**
     * Mencari semua prasyarat (langsung dan tidak langsung) MK ke-i yang belum lulus
     * dengan DFS, lalu mengurutkannya berdasarkan semester.
     */
    public DaftarInt prasyaratBelumLulus(int i, boolean[] lulus) {
        boolean[] dikunjungi = new boolean[jumlah];
        DaftarInt hasil = new DaftarInt();
        telusuri(i, lulus, dikunjungi, hasil);
        urutkan(hasil);
        return hasil;
    }

    private void telusuri(int i, boolean[] lulus, boolean[] dikunjungi, DaftarInt hasil) {
        for (int k = 0; k < prasyarat[i].ukuran(); k++) {
            int p = prasyarat[i].ambil(k);
            if (lulus[p] || dikunjungi[p]) {
                continue;
            }
            dikunjungi[p] = true;
            hasil.tambah(p);
            telusuri(p, lulus, dikunjungi, hasil);
        }
    }

    /** Insertion sort: semester kecil lebih dulu, jika sama urut menurut nomor simpul. */
    private void urutkan(DaftarInt d) {
        for (int a = 1; a < d.ukuran(); a++) {
            int kunci = d.ambil(a);
            int b = a - 1;
            while (b >= 0 && lebihAwal(kunci, d.ambil(b))) {
                d.set(b + 1, d.ambil(b));
                b--;
            }
            d.set(b + 1, kunci);
        }
    }

    private boolean lebihAwal(int x, int y) {
        int sx = daftarMk[x].semester;
        int sy = daftarMk[y].semester;
        return sx < sy || (sx == sy && x < y);
    }
}
