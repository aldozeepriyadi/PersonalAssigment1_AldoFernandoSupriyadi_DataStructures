public class Mahasiswa {
    
    // atribut dibuat private untuk menerapkan enkapsulasi.
    private String nama;
    private String nim;
    private String jurusan;
    private double ipk;

    // constructor untuk menginisialisasi data mahasiswa.
    public Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    public String getNim() {
        return nim;
    }

    public double getIpk() {
        return ipk;
    }

    // setter untuk memperbarui nilai IPK.
    public void setIpk(double ipk) {
        this.ipk = ipk;
    }

    // method untuk memperbarui IPK mahasiswa.
    public void updateIpk(double ipkBaru) {
        ipk = ipkBaru;
        System.out.println("Data berhasil diperbarui!");
        System.out.println("=== Data Mahasiswa ===");
        tampilkanInfo();
    }

    // method untuk menentukan status kelulusan berdasarkan IPK.
    public void cekKelulusan() {
        if (ipk >= 3.00) {
            System.out.println("Status: Lulus");
        } else {
            System.out.println("Status: Belum Lulus");
        }
    }

    // menentukan predikat akademik berdasarkan nilai IPK.
    public String hitungPredikat() {
        if (ipk >= 3.75) {
            return "Dengan Pujian";
        } else if (ipk >= 3.50) {
            return "Sangat Memuaskan";
        } else if (ipk >= 3.00) {
            return "Memuaskan";
        } else {
            return "Perlu Perbaikan";
        }
    }

    // method untuk menampilkan seluruh informasi mahasiswa.
    public void tampilkanInfo() {
        System.out.println("Nama: " + nama);
        System.out.println("NIM: " + nim);
        System.out.println("Jurusan: " + jurusan);
        System.out.printf("IPK: %.2f%n", ipk);
        cekKelulusan();
        System.out.println("Predikat: " + hitungPredikat());
        System.out.println();
    }
}
