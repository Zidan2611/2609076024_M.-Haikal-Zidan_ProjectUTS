Hukum Ohm merupakan salah satu konsep dasar dalam bidang Teknik Elektro yang menjelaskan hubungan antara tegangan, arus listrik, dan hambatan dalam suatu rangkaian. Hubungan ketiga besaran tersebut dinyatakan melalui rumus V = I × R, dengan V sebagai tegangan, I sebagai arus, dan R sebagai hambatan. Pemahaman mengenai Hukum Ohm sangat penting karena menjadi dasar dalam mempelajari perhitungan dan analisis rangkaian listrik. Namun, perhitungan secara manual membutuhkan ketelitian dan berpotensi menimbulkan kesalahan dalam memasukkan angka maupun melakukan operasi matematika. Oleh karena itu, diperlukan suatu cara yang dapat membantu proses perhitungan menjadi lebih mudah dan cepat.

Berdasarkan hal tersebut, dibuatlah program Analisis Hukum Ohm Berbasis Menu Menggunakan Bahasa Java sebagai penerapan materi Algoritma Pemrograman. Program ini dirancang untuk menghitung tegangan, arus, dan hambatan serta mengelompokkan nilai arus menjadi rendah, sedang, dan tinggi berdasarkan batas yang telah ditentukan. Dalam pembuatannya, program menerapkan konsep input dan output, operator aritmatika, percabangan, perulangan, serta validasi input. Dengan adanya program ini, diharapkan proses perhitungan besaran listrik menjadi lebih praktis sekaligus meningkatkan pemahaman mengenai penerapan algoritma dan pemrograman dalam bidang Teknik Elektro.

<img width="1291" height="1008" alt="flowchart_analisis_hukum_ohm drawio" src="https://github.com/user-attachments/assets/15c2e83d-43e8-4e74-acd8-acc08e16486c" />

1. Mulai
2. Inisialisasi variabel dan Scanner untuk menerima input pengguna.
3. Tampilkan menu utama:
   
  •	Menghitung tegangan.
  •	Menghitung arus.
  •	Menghitung hambatan.
  •	Analisis data kondisi arus.
  •	Informasi program.
  •	Keluar.
5. Masukkan pilihan menu.
6. Periksa pilihan menggunakan percabangan switch-case.
7. Jika memilih menu 1 (Menghitung Tegangan):
  •	Masukkan nilai arus dan hambatan.
  •	Periksa apakah nilai negatif.
  •	Jika negatif, tampilkan pesan kesalahan.
  •	Jika valid, hitung tegangan dengan rumus V = I × R.
  •	Tampilkan hasil tegangan dalam Volt.
8. Jika memilih menu 2 (Menghitung Arus):
  •	Masukkan nilai tegangan dan hambatan.
  •	Periksa apakah tegangan negatif atau hambatan kurang dari atau sama dengan nol.
  •	Jika tidak valid, tampilkan pesan kesalahan.
  •	Jika valid, hitung arus dengan rumus I = V / R.
  •	Tampilkan hasil arus dalam Ampere.
9. Jika memilih menu 3 (Menghitung Hambatan):
  •	Masukkan nilai tegangan dan arus.
  •	Periksa apakah tegangan negatif atau arus kurang dari atau sama dengan nol.
  •	Jika tidak valid, tampilkan pesan kesalahan.
  •	Jika valid, hitung hambatan dengan rumus R = V / I.
  •	Tampilkan hasil hambatan dalam Ohm.
10. Jika memilih menu 4 (Analisis Data Kondisi Arus):
  •	Masukkan jumlah data antara 1 sampai 10.
  •	Jika jumlah data tidak valid, minta input ulang.
  •	Ulangi proses pemasukan data arus menggunakan perulangan for.
  •	Periksa apakah nilai arus negatif.
  •	Jika negatif, minta input ulang.
  •	Jika valid, klasifikasikan kondisi arus:
    o	Kurang dari 1 A = Rendah.
    o	1 sampai 5 A = Sedang.
    o	Lebih dari 5 A = Tinggi.
  •	Hitung jumlah data pada setiap kategori.
  •	Tampilkan hasil analisis.
11. Jika memilih menu 5 (Informasi Program):
  •	Tampilkan nama program.
  •	Tampilkan bahasa pemrograman.
  •	Tampilkan rumus Hukum Ohm.
  •	Tampilkan batas klasifikasi arus.
12. Jika memilih menu 6:
  •	Tampilkan pesan program selesai.
  •	Akhiri program.
13. Jika pilihan tidak tersedia:
  - Tampilkan pesan kesalahan.
13. Jika pilihan bukan 6, tekan Enter untuk kembali ke menu utama.
14. Selesai.
