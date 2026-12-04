# Proyek 2 ASD: Sistem Rekomendasi Pengambilan Mata Kuliah

Program Java yang menampilkan mata kuliah yang bisa diambil di semester berikutnya dan
yang belum bisa diambil beserta alasannya, berdasarkan `matakuliah.csv`, `prasyarat.csv`,
dan `mhs_xx.txt`.

Seluruh struktur data dibuat sendiri (tanpa `java.util`):
`DaftarInt` (array dinamis), `TabelHash` (hash table, separate chaining),
dan `GrafPrasyarat` (graf berarah, adjacency list). Detail ada di `laporan/Laporan_Proyek2_ASD.pdf`.

## Struktur
- `src/` kode sumber Java
- `data/` berkas masukan contoh
- `laporan/` laporan PDF

## Cara menjalankan
```bash
javac -d out src/*.java
java -cp out Main data/matakuliah.csv data/prasyarat.csv data/mhs_01.txt
```

## Anggota Kelompok
- Muhammad Keany Algamelly - 255150707111068
- M.Revan Firjatullah - 255150707111075
- Vivaldy O Sitorus - 25515070711108
