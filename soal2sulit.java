
import java.util.Scanner;

public class soal2sulit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Input ukuran matriks
        System.out.println("=== PROGRAM PENJUMLAHAN MATRIKS ===");
        System.out.print("Masukkan jumlah baris: ");
        int baris = input.nextInt();
        System.out.print("Masukkan jumlah kolom: ");
        int kolom = input.nextInt();
        
        // Deklarasi matriks
        int[][] matriks1 = new int[baris][kolom];
        int[][] matriks2 = new int[baris][kolom];
        int[][] hasilJumlah = new int[baris][kolom];
        
        // Input matriks pertama
        System.out.println("\n--- INPUT MATRIKS PERTAMA ---");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print("Elemen [" + i + "][" + j + "]: ");
                matriks1[i][j] = input.nextInt();
            }
        }
        
        // Input matriks kedua
        System.out.println("\n--- INPUT MATRIKS KEDUA ---");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print("Elemen [" + i + "][" + j + "]: ");
                matriks2[i][j] = input.nextInt();
            }
        }
        
        // Proses penjumlahan matriks
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                hasilJumlah[i][j] = matriks1[i][j] + matriks2[i][j];
            }
        }
        
        // Tampilkan hasil
        System.out.println("\n=== HASIL PENJUMLAHAN ===");
        
        System.out.println("\nMatriks 1:");
        tampilkanMatriks(matriks1, baris, kolom);
        
        System.out.println("\nMatriks 2:");
        tampilkanMatriks(matriks2, baris, kolom);
        
        System.out.println("\nHasil Penjumlahan:");
        tampilkanMatriks(hasilJumlah, baris, kolom);
        
        input.close();
    }
    
    // Method untuk menampilkan matriks
    public static void tampilkanMatriks(int[][] matriks, int baris, int kolom) {
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print(matriks[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
