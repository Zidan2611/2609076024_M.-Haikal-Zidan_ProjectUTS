
import java.util.Scanner;

public class AnalisisHukumOhm {

    // Batas klasifikasi arus
    static final double BATAS_RENDAH = 1.0;
    static final double BATAS_SEDANG = 5.0;

    // Membaca input bilangan bulat
    static int bacaInteger(Scanner input, String pesan) {
        while (true) {
            System.out.print(pesan);
            try {
                return Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa bilangan bulat!");
            }
        }
    }

    // Membaca input bilangan desimal
    static double bacaDouble(Scanner input, String pesan) {
        while (true) {
            System.out.print(pesan);
            try {
                double nilai = Double.parseDouble(input.nextLine());

                if (Double.isNaN(nilai) || Double.isInfinite(nilai)) {
                    System.out.println("Input harus berupa angka yang valid!");
                } else {
                    return nilai;
                }
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka!");
            }
        }
    }

    // Validasi angka tidak boleh negatif
    static double bacaNonNegatif(Scanner input, String pesan) {
        while (true) {
            double nilai = bacaDouble(input, pesan);

            if (nilai >= 0) {
                return nilai;
            }

            System.out.println("Nilai tidak boleh negatif!");
        }
    }

    // Validasi angka harus lebih dari nol
    static double bacaPositif(Scanner input, String pesan) {
        while (true) {
            double nilai = bacaDouble(input, pesan);

            if (nilai > 0) {
                return nilai;
            }

            System.out.println("Nilai harus lebih dari nol!");
        }
    }

    // Klasifikasi kondisi arus
    static String klasifikasiArus(double arus) {
        if (arus < BATAS_RENDAH) {
            return "Rendah";
        } else if (arus <= BATAS_SEDANG) {
            return "Sedang";
        } else {
            return "Tinggi";
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int menu;
        int jumlahData;
        int rendah = 0, sedang = 0, tinggi = 0;

        double tegangan, arus, hambatan;

        do {
            System.out.println("\n==================================");
            System.out.println("       ANALISIS HUKUM OHM");
            System.out.println("==================================");
            System.out.println("1. Menghitung Tegangan");
            System.out.println("2. Menghitung Arus");
            System.out.println("3. Menghitung Hambatan");
            System.out.println("4. Analisis Data Kondisi Arus");
            System.out.println("5. Informasi Program");
            System.out.println("6. Keluar");
            System.out.println("==================================");

            menu = bacaInteger(input, "Pilih menu: ");

            switch (menu) {

                case 1:
                    System.out.println("\n--- MENGHITUNG TEGANGAN ---");

                    arus = bacaNonNegatif(input, "Masukkan arus (A): ");
                    hambatan = bacaNonNegatif(input, "Masukkan hambatan (Ohm): ");

                    tegangan = arus * hambatan;

                    System.out.println("Tegangan = " + tegangan + " Volt");
                    break;

                case 2:
                    System.out.println("\n--- MENGHITUNG ARUS ---");

                    tegangan = bacaNonNegatif(input, "Masukkan tegangan (V): ");
                    hambatan = bacaPositif(input, "Masukkan hambatan (Ohm): ");

                    arus = tegangan / hambatan;

                    System.out.println("Arus = " + arus + " Ampere");
                    break;

                case 3:
                    System.out.println("\n--- MENGHITUNG HAMBATAN ---");

                    tegangan = bacaNonNegatif(input, "Masukkan tegangan (V): ");
                    arus = bacaPositif(input, "Masukkan arus (A): ");

                    hambatan = tegangan / arus;

                    System.out.println("Hambatan = " + hambatan + " Ohm");
                    break;

                case 4:
                    System.out.println("\n--- ANALISIS DATA KONDISI ARUS ---");

                    jumlahData = bacaInteger(input,
                            "Masukkan jumlah data (1-10): ");

                    while (jumlahData < 1 || jumlahData > 10) {
                        System.out.println(
                                "Jumlah data harus antara 1 sampai 10!");
                        jumlahData = bacaInteger(input,
                                "Masukkan jumlah data (1-10): ");
                    }

                    rendah = 0;
                    sedang = 0;
                    tinggi = 0;

                    for (int i = 1; i <= jumlahData; i++) {

                        System.out.println("\nData arus ke-" + i);

                        arus = bacaNonNegatif(input,
                                "Masukkan arus (A): ");

                        String kondisi = klasifikasiArus(arus);

                        System.out.println("Kondisi arus: " + kondisi);

                        if (kondisi.equals("Rendah")) {
                            rendah++;
                        } else if (kondisi.equals("Sedang")) {
                            sedang++;
                        } else {
                            tinggi++;
                        }
                    }

                    System.out.println("\n--- HASIL ANALISIS ---");
                    System.out.println("Arus rendah : " + rendah + " data");
                    System.out.println("Arus sedang : " + sedang + " data");
                    System.out.println("Arus tinggi : " + tinggi + " data");

                    break;

                case 5:
                    System.out.println("\n--- INFORMASI PROGRAM ---");
                    System.out.println("Nama Program : Analisis Hukum Ohm");
                    System.out.println("Bahasa       : Java");
                    System.out.println("Rumus Tegangan : V = I x R");
                    System.out.println("Rumus Arus     : I = V / R");
                    System.out.println("Rumus Hambatan : R = V / I");
                    System.out.println("Batas arus rendah : < 1 A");
                    System.out.println("Batas arus sedang : 1-5 A");
                    System.out.println("Batas arus tinggi : > 5 A");
                    break;

                case 6:
                    System.out.println("\nProgram selesai.");
                    System.out.println("Terima kasih telah menggunakan program.");
                    break;

                default:
                    System.out.println("Pilihan menu tidak tersedia!");
            }

            if (menu != 6) {
                System.out.println(
                        "\nTekan Enter untuk kembali ke menu utama...");
                input.nextLine();
            }

        } while (menu != 6);

        input.close();
    }
}
