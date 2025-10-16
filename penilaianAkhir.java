import java.util.Scanner;

public class penilaianAkhir {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("===== INPUT DATA MAHASISWA =====");
        System.out.print("Nama  : " );
        String nama = sc.nextLine();
        System.out.print("NIM   : ");
        String nim = sc.nextLine();

        System.out.println("\n--- Mata Kuliah 1: Algoritma dan Pemrograman ---");
        System.out.print("Nilai UTS   : ");
        double nilaiUts1 = sc.nextDouble();
        System.out.print("Nilai UAS   : ");
        double nilaiUas1 = sc.nextDouble();
        System.out.print("Nilai Tugas : ");
        double nilaiTugas1 = sc.nextDouble();

        double nilaiAkhir1 = (nilaiUts1 * 0.3) + (nilaiUas1 * 0.4) + (nilaiTugas1 * 0.3);
        String huruf1, status1;

        if (nilaiAkhir1 >80 && nilaiAkhir1 <=100) {
            huruf1 = "A";
            } else if (nilaiAkhir1 >73 && nilaiAkhir1 <=80) {
                huruf1 = "B+";
            } else if (nilaiAkhir1 >65 && nilaiAkhir1 <=73) {
                huruf1 = "B";
            } else if (nilaiAkhir1 >60 && nilaiAkhir1 <=65) {
                huruf1 = "C+";
            } else if (nilaiAkhir1 >50 && nilaiAkhir1 <=60) {
                huruf1 = "C";
            } else if (nilaiAkhir1 >39 && nilaiAkhir1 <=50) {
                huruf1 = "D";
        } else {
            huruf1 = "E";
        }

        if (nilaiAkhir1 >= 60) {
            status1 = "LULUS";
        } else {
            status1 = "TIDAK LULUS";
        }
        
        System.out.println("\n--- Mata Kuliah 2: Struktur Data ---");
        System.out.print("Nilai UTS   : ");
        double nilaiUts2 = sc.nextDouble();
        System.out.print("Nilai UAS   : ");
        double nilaiUas2 = sc.nextDouble();
        System.out.print("Nilai Tugas : ");
        double nilaiTugas2 = sc.nextDouble();

        double nilaiAkhir2 = (nilaiUts2 * 0.3) + (nilaiUas2 * 0.4) + (nilaiTugas2 * 0.3);
        String huruf2, status2;

        if (nilaiAkhir2 >80 && nilaiAkhir2 <=100) {
            huruf2 = "A";
            } else if (nilaiAkhir2 >73 && nilaiAkhir2 <=80) {
                huruf2 = "B+";
            } else if (nilaiAkhir2 >65 && nilaiAkhir2 <=73) {
                huruf2 = "B";
            } else if (nilaiAkhir2 >60 && nilaiAkhir2 <=65) {
                huruf2 = "C+";
            } else if (nilaiAkhir2 >50 && nilaiAkhir2 <=60) {
                huruf2 = "C";
            } else if (nilaiAkhir2 >39 && nilaiAkhir2 <=50) {
                huruf2 = "D";
        } else
            huruf2 = "E";

        if (nilaiAkhir2 >= 60) {
            status2 = "LULUS";
        } else
            status2 = "TIDAK LULUS";

        double rataRata = (nilaiAkhir1 + nilaiAkhir2) / 2;
        String statusSemester;
        
        if (status1.equals("LULUS") && status2.equals("LULUS")) { 
            if (rataRata >= 70) {
                statusSemester = "LULUS";
            } else {
                statusSemester = "TIDAK LULUS";
            }
        } else {
            statusSemester = "TIDAK LULUS rata-rata < 70";
        }
        
        System.out.println("\n================== HASIL PENILAIAN AKADEMIK ==================");
        System.out.println("Nama  :" +nama);
        System.out.println("NIM   :" +nim);
        System.out.printf("\n%-25s %-8s %-8s %-8s %-12s %-12s %-12s%n","Mata Kuliah", "UTS", "UAS", "Tugas", "Nilai Akhir", "Nilai Huruf", "Status");
        System.out.println("------------------------------------------------------------------------------------");
        System.out.printf("%-25s %-8.0f %-8.0f %-8.0f %-12.2f %-12s %-12s%n","Algoritma Pemrograman", nilaiUts1, nilaiUas1, nilaiTugas1, nilaiAkhir1, huruf1, status1);
        System.out.printf("%-25s %-8.0f %-8.0f %-8.0f %-12.2f %-12s %-12s%n","Struktur Data", nilaiUts2, nilaiUas2, nilaiTugas2, nilaiAkhir2, huruf2, status2);
        System.out.println("\nRata-rata Nilai Akhir : " +rataRata);
        System.out.println("Status Semester       : " + statusSemester);

    }
}