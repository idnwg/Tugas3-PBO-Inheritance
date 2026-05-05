//NAMA : Muhamad Wildan Mubarok
//NIM  : 20240040017
//KELAS: TI24C 



import java.util.Scanner;
import java.util.ArrayList;

class Mahasiswa {
    String nim, nama;
    int nilai;
    String grade, status;

    public Mahasiswa(String nim, String nama, int nilai) {
        this.nim = nim;
        this.nama = nama;
        this.nilai = nilai;
        tentukanGrade();
    }

    private void tentukanGrade() {
        if (nilai >= 80 && nilai <= 100) {
            grade = "A"; status = "lulus";
        } else if (nilai >= 70) {
            grade = "B"; status = "lulus";
        } else if (nilai >= 60) {
            grade = "C"; status = "lulus";
        } else if (nilai >= 50) {
            grade = "D"; status = "tidak lulus";
        } else if (nilai < 50 && nilai >= 0) {
            grade = "E"; status = "tidak lulus";
        } else {
            grade = "Salah"; status = "Input nilai anda salah";
        }
    }
}

public class TugasPBO {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            ArrayList<Mahasiswa> listMhs = new ArrayList<>();
            
            System.out.print("Masukkan jumlah mahasiswa: ");
            int jumlah = input.nextInt();

            for (int i = 0; i < jumlah; i++) {
                System.out.println("Data ke-" + (i+1));
                System.out.print("NIM  : "); String nim = input.next();
                System.out.print("Nama : "); String nama = input.next();
                System.out.print("Nilai: "); int nilai = input.nextInt();
                listMhs.add(new Mahasiswa(nim, nama, nilai));
            }

            double totalNilai = 0;
            int lulus = 0, tidakLulus = 0, gradeA = 0, gradeB = 0, gradeD = 0;
            String namaLulus = "", namaTidakLulus = "", namaA = "", namaB = "", namaD = "";

            for (Mahasiswa m : listMhs) {
                System.out.println("NIM: " + m.nim + "\nNama: " + m.nama + "\nNilai: " + m.nilai + "\nGrade: " + m.grade + "\n===");
                totalNilai += m.nilai;
                if (m.status.equals("lulus")) { lulus++; namaLulus += m.nama + ", "; }
                else { tidakLulus++; namaTidakLulus += m.nama + ", "; }
                
                if (m.grade.equals("A")) { gradeA++; namaA += m.nama + ", "; }
                else if (m.grade.equals("B")) { gradeB++; namaB += m.nama + ", "; }
                else if (m.grade.equals("D")) { gradeD++; namaD += m.nama + ", "; }
            }

            System.out.println("Jumlah Mahasiswa : " + listMhs.size());
            System.out.println("Jumlah Mahasiswa yg Lulus: " + lulus + " yaitu " + namaLulus);
            System.out.println("Jumlah Mahasiswa yg Tidak Lulus: " + tidakLulus + " yaitu " + namaTidakLulus);
            System.out.println("Jumlah Mahasiswa dengan Nilai A=" + gradeA + " yaitu " + namaA);
            System.out.println("Jumlah Mahasiswa dengan Nilai B=" + gradeB + " yaitu " + namaB);
            System.out.println("Jumlah Mahasiswa dengan Nilai D=" + gradeD + " yaitu " + namaD);
            System.out.println("Rata-rata nilai mahasiswa adalah: " + (totalNilai / listMhs.size()));
        }
    }
}
