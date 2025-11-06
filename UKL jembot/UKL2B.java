import java.util.Scanner;

public class UKL2B {
    public static void main(String[] args) {
        double r,t,hv;
        Scanner scanner = new Scanner(System.in);
        System.out.print("alas tabung (r): ");
        r = scanner.nextDouble();
        System.out.print("tinggi tabung (t): ");
        t = scanner.nextDouble(); 
            hv =3.14*r*r*t;       
       
       System.out.println("volume tabung adalah:"+hv);
        scanner.close();
    }
}