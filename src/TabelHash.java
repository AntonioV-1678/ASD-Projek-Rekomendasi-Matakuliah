/**
 * Hash table buatan sendiri: key berupa String (kode MK), nilai berupa int (nomor MK).
 * Tabrakan ditangani dengan chaining (linked list pada tiap bucket).
 */
public class TabelHash {

    private static class Entri {
        String kunci;
        int nilai;
        Entri berikut;
    }

    private Entri[] bucket = new Entri[64];

    private int hash(String kunci) {
        int h = 0;
        for (int i = 0; i < kunci.length(); i++) {
            h = (h * 31 + kunci.charAt(i)) % bucket.length;
        }
        return h;
    }

    public void taruh(String kunci, int nilai) {
        Entri baru = new Entri();
        baru.kunci = kunci;
        baru.nilai = nilai;
        int idx = hash(kunci);
        baru.berikut = bucket[idx];
        bucket[idx] = baru;
    }

    /** Mengembalikan nilai untuk kunci, atau -1 jika tidak ditemukan. */
    public int ambil(String kunci) {
        Entri e = bucket[hash(kunci)];
        while (e != null) {
            if (e.kunci.equals(kunci)) {
                return e.nilai;
            }
            e = e.berikut;
        }
        return -1;
    }
}
