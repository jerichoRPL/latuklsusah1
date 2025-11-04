import java.util.Scanner;

public class UklSusah1 {
     public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Meminta jumlah siswa
        System.out.print("Masukkan jumlah siswa: ");
        int jumlahSiswa = input.nextInt();

        // Variabel untuk menampung total nilai
        double totalNilai = 0;

        // Memasukkan nilai-nilai siswa
        for (int i = 1; i <= jumlahSiswa; i++) {
            System.out.print("Masukkan nilai siswa ke-" + i + ": ");
            double nilai = input.nextDouble();
            totalNilai += nilai;
        }

        // Menghitung rata-rata
        double rataRata = totalNilai / jumlahSiswa;

        // Menampilkan hasil
        System.out.println("-----------------------------");
        System.out.println("Total Nilai: " + totalNilai);
        System.out.println("Rata-rata Nilai: " + rataRata);

        
}
}

