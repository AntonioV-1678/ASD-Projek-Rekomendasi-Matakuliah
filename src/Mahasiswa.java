
public class Mahasiswa {
    public String semesterBerikutnya = "";
    public String[] kodeLulus = new String[100];
    public int jumlahLulus = 0;

    public void tambahLulus(String kode) {
        kodeLulus[jumlahLulus] = kode;
        jumlahLulus++;
    }
}
