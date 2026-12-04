Repository ini dibuat untuk mengumpulkan LA file aktivitas Java yang berasal dari project praktikum.

## File yang Dikumpulkan

### `MahasiswaAktif.java`

File ini berisi class `MahasiswaAktif` yang merupakan turunan dari class abstrak `Mahasiswa`.

Class tersebut memiliki dua bagian utama:

- **Constructor `MahasiswaAktif(String nama, String npm)`**: meneruskan nilai nama dan NPM ke constructor class induk menggunakan `super(nama, npm)`.
- **Method `tampilkanStatus()`**: mengimplementasikan method abstrak dari class `Mahasiswa` dan menampilkan teks `Status: Mahasiswa Aktif`.

Dengan inheritance, `MahasiswaAktif` dapat menggunakan data dan method yang disediakan oleh class `Mahasiswa`, sekaligus memberikan implementasi status khusus untuk mahasiswa aktif.

> **Catatan:** `MahasiswaAktif.java` membutuhkan class induk `Mahasiswa.java` agar dapat dikompilasi. Sesuai instruksi aktivitas, repository ini hanya mengumpulkan satu file aktivitas Java beserta README.

## Apa Itu Git?

Git adalah sistem version control terdistribusi yang digunakan untuk mencatat dan mengelola perubahan pada file proyek. Dengan Git, pengembang dapat melihat riwayat perubahan, kembali ke versi sebelumnya, serta mengembangkan fitur melalui branch.

## Manfaat Git dalam Kerja Sama Tim

Git membantu kerja sama tim karena setiap anggota dapat mengerjakan bagian proyek masing-masing, menyimpan perubahan, dan menggabungkan pekerjaan ke branch utama. Riwayat commit membantu tim mengetahui siapa yang mengubah file dan apa saja perubahan yang dilakukan. Repository online seperti GitHub juga memudahkan anggota tim untuk berbagi kode, melakukan review, dan menjaga agar pekerjaan tetap terorganisasi.

## Perintah Git yang Digunakan

```bash
git init
git add README.md MahasiswaAktif.java
git commit -m "Menambahkan aktivitas MahasiswaAktif dan README"
git branch -M main
git remote add origin https://github.com/USERNAME/NAMA-REPOSITORY.git
git push -u origin main
```

Ganti `USERNAME` dan `NAMA-REPOSITORY` dengan username GitHub serta nama repository yang dibuat.
