# QuestFirebase_0046

Activity 12 - Firebase 2 · Pengembangan Aplikasi Mobile

Aplikasi Android untuk mengelola data siswa menggunakan Kotlin, Jetpack Compose, Navigation Compose, ViewModel, dan Cloud Firestore.

Repositori pengumpulan [QuestFirebase_0046](https://github.com/Kysohee18/QuestFirebase_0046).

## Fitur

- Menampilkan daftar siswa beserta nama, alamat, dan nomor telepon.
- Menambah siswa melalui tombol +.
- Membuka kartu siswa untuk melihat detail.
- Mengubah data melalui tombol edit pada halaman detail.
- Menghapus data dengan dialog konfirmasi.
- Menampilkan status pemuatan dan kegagalan, serta menyediakan tombol coba lagi saat pembacaan gagal.

## Struktur sesuai materi

| Berkas | Fungsi |
| --- | --- |
| [RepositorySiswa.kt](app/src/main/java/com/example/firebase14/repository/repositorySiswa.kt) | Operasi baca, tambah, edit, dan hapus di Firestore |
| [DetailViewModel.kt](app/src/main/java/com/example/firebase14/viewmodel/DetailViewModel.kt) | Memuat detail dan menangani status hapus |
| [EditViewModel.kt](app/src/main/java/com/example/firebase14/viewmodel/EditViewModel.kt) | Memuat data awal, memvalidasi, dan menyimpan perubahan |
| [PenyediaViewModel.kt](app/src/main/java/com/example/firebase14/viewmodel/PenyediaViewModel.kt) | Menyediakan ViewModel dan repository |
| [HalamanHome.kt](app/src/main/java/com/example/firebase14/view/HalamanHome.kt) | Daftar siswa dan tombol tambah |
| [HalamanDetail.kt](app/src/main/java/com/example/firebase14/view/HalamanDetail.kt) | Kartu detail, tombol edit, dan konfirmasi hapus |
| [HalamanEdit.kt](app/src/main/java/com/example/firebase14/view/HalamanEdit.kt) | Form perubahan data |
| [PetaNavigasi.kt](app/src/main/java/com/example/firebase14/view/controllNavigasi/PetaNavigasi.kt) | Navigasi home, tambah, detail, dan edit |

## Screenshot operasi

Screenshot berikut diambil dari aplikasi yang berjalan di emulator Android, dengan layar penuh tanpa dipotong. Data yang digunakan adalah data uji.

### 1. Halaman awal
![Halaman awal](docs/screenshots/11-home-current.png)

### 2. Form tambah
![Form tambah](docs/screenshots/12-entry-current.png)

### 3. Isi data siswa
![Form terisi](docs/screenshots/13-entry-filled.png)

### 4. Daftar setelah tambah
![Daftar siswa](docs/screenshots/14-list-current.png)

### 5. Detail siswa
![Detail siswa](docs/screenshots/15-detail-current.png)

### 6. Form edit
![Form edit](docs/screenshots/16-edit-current.png)

### 7. Perubahan pada form
![Form edit terisi](docs/screenshots/17-edit-filled-current.png)

### 8. Detail setelah edit
![Detail diperbarui](docs/screenshots/18-updated-detail.png)

### 9. Konfirmasi hapus
![Konfirmasi hapus](docs/screenshots/19-delete-confirm.png)

### 10. Daftar setelah hapus
![Daftar setelah hapus](docs/screenshots/20-deleted-current.png)

## Menjalankan aplikasi

1. Buka proyek di Android Studio dan sinkronkan Gradle.
2. Gunakan konfigurasi Firebase yang sesuai dengan `applicationId` dan pastikan Cloud Firestore tersedia untuk koleksi `siswa`.
3. Jalankan aplikasi pada perangkat atau emulator yang memenuhi `minSdk` proyek dan memiliki koneksi internet.
4. Tekan + untuk menambah data, lalu pilih kartu siswa untuk membuka detail.

Build dan unit test dapat dijalankan melalui PowerShell.

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest
```
