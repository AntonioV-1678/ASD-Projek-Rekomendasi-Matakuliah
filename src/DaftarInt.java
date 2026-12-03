/**
 * Array dinamis buatan sendiri untuk menyimpan bilangan bulat.
 * Jika penuh, kapasitas digandakan.
 */
public class DaftarInt {
    private int[] isi = new int[4];
    private int ukuran = 0;

    public void tambah(int nilai) {
        if (ukuran == isi.length) {
            int[] baru = new int[isi.length * 2];
            for (int i = 0; i < ukuran; i++) {
                baru[i] = isi[i];
            }
            isi = baru;
        }
        isi[ukuran] = nilai;
        ukuran++;
    }

    public int ambil(int indeks) {
        return isi[indeks];
    }

    public void set(int indeks, int nilai) {
        isi[indeks] = nilai;
    }

    public int ukuran() {
        return ukuran;
    }
}
