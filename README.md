
📘 Pertemuan 6 – Implementasi Class dan Object

📂 Folder: tugas06PBO/src/tugas06pbo

Pertemuan ini berfokus pada pemahaman konsep dasar Class dan Object dalam Java, termasuk penerapan immutability.
Melalui latihan ini, mahasiswa mempelajari bagaimana objek dibuat, dihubungkan, dan berinteraksi melalui atribut serta metode.

🧩 Daftar File

Student.java

Team.java

ImmutableStudent.java

Main.java

📝 Deskripsi

Student → merepresentasikan data dan perilaku mahasiswa.

Team → menampung kumpulan objek Student.

ImmutableStudent → contoh penerapan kelas immutable, yaitu objek yang nilainya tidak bisa diubah setelah dibuat.

Main → berfungsi sebagai titik eksekusi utama untuk menampilkan hasil dari interaksi antar-class.

Program ini memperkenalkan konsep dasar enkapsulasi, pembuatan objek, dan pemanggilan metode antar-class.


🧠 Pertemuan 7 – Inheritance, Polymorphism, dan Abstract Class

📂 Folder: latihan01/src/latihan1

Pertemuan ini mengembangkan konsep PBO dengan menambahkan pewarisan (inheritance), polimorfisme (polymorphism), serta penggunaan kelas abstrak (abstract class).
Tugas dibagi menjadi tiga latihan untuk memperlihatkan berbagai bentuk hubungan antar-class.

🧩 Latihan 1 – Kendaraan

Menunjukkan konsep inheritance dan method overriding.

Vehicle → kelas induk dengan metode start().

Car dan Motorcycle → kelas turunan yang meng-override metode start() untuk perilaku berbeda.

🧩 Latihan 2 – Bank

Menunjukkan inheritance dan casting (instanceof) antar-class.

Account → kelas dasar untuk akun bank.

SavingsAccount → menambahkan fitur bunga (addInterest()).

CheckingAccount → memiliki batas overdraft.

🧩 Latihan 3 – Shape

Menunjukkan abstract class dan polymorphism.

Shape → kelas abstrak dengan metode area().

Triangle, Rectangle, Circle → menghitung luas berdasarkan bentuk masing-masing.
