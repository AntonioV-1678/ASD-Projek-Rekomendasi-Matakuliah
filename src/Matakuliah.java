
public class Matakuliah {
    public String kode;
    public String nama;
    public int sks;
    public int semester;
    public String tawaran;

    public Matakuliah(String kode, String nama, int sks, int semester, String tawaran) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
        this.semester = semester;
        this.tawaran = tawaran;
    }

    public boolean ditawarkan(String semesterBerikutnya) {
        return tawaran.equalsIgnoreCase("Keduanya")
                || tawaran.equalsIgnoreCase(semesterBerikutnya);
    }
}
