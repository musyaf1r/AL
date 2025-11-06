import java.util.Scanner;
public class UKL3A{

    public static void main(String[] args) {
      Scanner a = new Scanner(System.in);

     
      int s,n;
      
    System.out.print("jumlah siswa: ");
    s=a.nextInt();
    System.out.print("Seluruh nilai siswa: ");
    n=a.nextInt();
    double r;
 
r= n / s;
System.out.println("rata rata nilai siswa adalah: "+r);
System.out.println("\n");

a.close();
    }
}