import java.util.Scanner;
public class UKL3B {
  public static void main(String[] args) {
      Scanner a = new Scanner(System.in);
   
       
        int baris, kolom;
       
        System.out.print("Masukkan jumlah baris (m): ");
        baris = a.nextInt();
        System.out.print("Masukkan jumlah kolom (n): ");
        kolom = a.nextInt();

        
        int [][] matriksA = new int [baris][kolom];
        int[][] matriksB = new int[baris][kolom];
        int[][] hasilMatriks = new int[baris][kolom];

        System.out.println("\n Matriks A (" + baris + "x" + kolom + "):");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.printf("Elemen A baris[%d] kolom[%d]: ", i + 1, j + 1);
                matriksA[i][j] = a.nextInt();
            }
        }
        
        
        System.out.println("\nMatriks B (" + baris + "x" + kolom + "):");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.printf("Elemen B baris[%d] kolom[%d]: ", i + 1, j + 1);
                matriksB[i][j] = a.nextInt();
            }
        }
        
        
        System.out.println("\nHasil Penjumlahan Matriks A dan B:");
        for (int i = 0; i < baris; i++) {
            System.out.print("|");
            for (int j = 0; j < kolom; j++) {
                
                hasilMatriks[i][j] = matriksA[i][j] + matriksB[i][j];
                System.out.printf("%4d", hasilMatriks[i][j]); 
            }
            System.out.println(" |");
        }
        
        a.close();
    }
}
        
    

