import java.util.Scanner;

public class Main {
    // method untuk menampilkan seluruh data mahasiswa menggunakan loop.
    public static void tampilkanSemuaMahasiswa(Mahasiswa[] daftarMahasiswa) {
        System.out.println("=== Data Mahasiswa ===");
        for (Mahasiswa mahasiswa : daftarMahasiswa) {
            mahasiswa.tampilkanInfo();
        }
    }

    // method untuk menerima input NIM dan IPK baru, lalu memperbarui data mahasiswa.
    public static void UpdateIPK(Mahasiswa[] daftarMahasiswa, Scanner input) {
        System.out.print("Masukkan NIM mahasiswa yang ingin diupdate: ");
        String nimCari = input.nextLine();

        System.out.print("Masukkan IPK baru: ");
        double ipkBaru = input.nextDouble();
        input.nextLine();

        for (int i = 0; i < daftarMahasiswa.length; i++) {
            if (daftarMahasiswa[i].getNim().equals(nimCari)) {
                daftarMahasiswa[i].updateIpk(ipkBaru);
                return;
            }
        }

        System.out.println("Mahasiswa dengan NIM " + nimCari + " tidak ditemukan.");
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // menyimpan objek mahasiswa ke dalam array.
        Mahasiswa[] daftarMahasiswa = new Mahasiswa[5];
        daftarMahasiswa[0] = new Mahasiswa("Andi Pratama", "2440001", "Teknik Informatika", 3.75);
        daftarMahasiswa[1] = new Mahasiswa("Budi Santoso", "2440002", "Sistem Informasi", 3.40);
        daftarMahasiswa[2] = new Mahasiswa("Citra Lestari", "2440003", "Teknik Informatika", 3.90);
        daftarMahasiswa[3] = new Mahasiswa("Joni Suhartono", "2440004", "Teknik Industri", 3.00);
        daftarMahasiswa[4] = new Mahasiswa("Bulan Suci", "2440005", "Akuntansi", 3.20);

        int pilihan;

        // logika utama program menggunakan menu.
        do {
            System.out.println("=== Menu Data Mahasiswa ===");
            System.out.println("1. Tampilkan Data Mahasiswa");
            System.out.println("2. Update IPK Mahasiswa");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    tampilkanSemuaMahasiswa(daftarMahasiswa);
                    break;
                case 2:
                    UpdateIPK(daftarMahasiswa, input);
                    break;
                case 3:
                    System.out.println("Terima kasih.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
                    System.out.println();
                    break;
            }
        } while (pilihan != 3);

        input.close();
    } 
}
