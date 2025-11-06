import java.util.Scanner;
import java.util.ArrayList;
public class tes {

    
    public static void main(String[] args) {
        Scanner j = new Scanner (System.in);
        ArrayList k = new ArrayList<>();
            int s;
            System.out.print("masukan nomer: ");
s=j.nextInt();  
System.out.println("\nangka yang di masukan: "+s);

String [] nama  = { "aiko", "dafy", "abe", "sipa", "ariq" };
System.out.println(nama[s]);

String [] c  = { "j", "a", "w", "a"," ", "h", "a","m","a" };
        int f=0;
            while ( f < c.length) {
                System.out.print(c [f]);
                f++;
            }
            System.out.println("\n");
            int n;
            System.out.println("1.daftar");
            System.out.println("2.hari");
            System.out.print("Pilih nomer :");
            n=j.nextInt();
            if (n == 1) {
                System.out.println("tiket");
                System.out.println("harga");
            }else if (n==2) {
                String[] hari ={ " ","senin","selasa","rabu","kamis","jumat","sabtu","minggu"};
                int h;
                System.out.println("\nhari ke?" );
                h=j.nextInt();
                if (h>=1 && h<=7) {
                    System.out.println(hari[h]);
                }else{
                System.out.println("hari tidak terdeteksi");
                }
            }

                String[] istri={"","hutao","furina","mahiru","Fineshyt"};
                for (int i = 1; i < istri.length; i++) {
                    System.out.println("Istri ke "+i+" yaitu: "+istri[i]);
                }
System.out.println        ("\n=======SONG=======");
        System.out.println("1. Multo");
        System.out.println("2. Back to friend");
        System.out.println("3. About you");
        System.out.println("4. Gemuruh riuh");
        System.out.println("------------------");

        String[] song = {"", "Multo", "Back to friend", "About you", "Gemuruh riuh"};
        
        System.out.print("Masukkan angka (1-4): ");
        
     
        int pilihan = j.nextInt();
        

        if (pilihan >= 1 && pilihan < song.length) {
            String laguDipilih = song[pilihan];
            System.out.println("\nAnda memilih lagu: **" + laguDipilih + "**");

            System.out.println("=== DESKRIPSI ===");
            switch (pilihan) {
                case 1:
                    System.out.println("Lagu ini adalah balada misterius \ntentang pertemuan dengan masa lalu yang menghantui.");
                    break;
                case 2:
                    System.out.println("Sebuah track upbeat yang merayakan \npersahabatan lama yang kembali terjalin.");
                    break;
                case 3:
                    System.out.println("Lagu akustik yang sentimental, \nmenceritakan kenangan manis tentang seseorang yang istimewa.");
                    break;
                case 4:
                    System.out.println("Track rock energik dengan lirik \nyang menggambarkan semangat dan keramaian sebuah konser besar.");
                    break;
                default:
                    // Seharusnya tidak tercapai karena sudah ada if di atas, tapi baik untuk berjaga-jaga
                    System.out.println("Deskripsi tidak ditemukan.");
                    break;
            }
        } else {
            // Menangani input yang tidak valid (di luar 1-4)
            System.out.println("Pilihan tidak valid. Silakan masukkan angka antara 1 dan 4.");
        }

        j.close(); // Tutup objek Scanner setelah selesai
        }
  
    }    
