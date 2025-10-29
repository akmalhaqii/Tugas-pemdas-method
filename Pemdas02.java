import java.util.Scanner;

public class Pemdas02 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Menu:");
        System.out.println("1. Menghitung luas persegi panjang");
        System.out.println("2. Menghitung luas persegi");
        System.out.println("3. Menghitung luas lingkaran");
        System.out.println("4. Menghitung luas segitiga");
        System.out.print("Masukan pilihan anda :");
        int pilihan = input.nextInt();

        switch (pilihan) {
            case 1:
                System.out.println("Masukkan panjang :");
                int p = input.nextInt();
                System.out.println("Masukkan lebar :");
                int l = input.nextInt();
                persegiPanjang(p, l, input);
                break;
            case 2:
                System.out.println("Masukkan panjang sisi :");
                p = input.nextInt();
                persegiPanjang(p, input);
                break;
            case 3:
                System.out.println("Masukkan jari-jari:");
                double r = input.nextDouble();
                lingkaran(r, input);
                break;
            case 4:
                System.out.println("Masukkan alas :");
                int A = input.nextInt();
                System.out.println("Masukkan tinggi :");
                int T = input.nextInt();
                segitiga(A, T, input);
                break;
            default:
                break;
        }
    }

    public static void persegiPanjang(int p, int l, Scanner input) {
        int luas = p * l;
        System.out.println("Luas : " + luas);
        ulang(input);
    }

    public static void persegiPanjang(int p, Scanner input) {
        int luas = p * p;
        System.out.println("Luas : " + luas);
        ulang(input);
    }

    public static void lingkaran(double r, Scanner input) {
        double luas = Math.PI * r * r;
        System.out.printf("%-12s: %.2f%n", "Luas", luas);
        ulang(input);
    }
    public static void segitiga(int A, int T, Scanner input){
        double luas = (double) A * T / 2;
        System.out.printf("%-12s: %.2f%n", "Luas", luas);
        ulang(input);
    }
    public static void ulang(Scanner input){
        System.out.println("Apakah anda ingin mengulangi program?");
        String lanjut = input.next();
        if(lanjut.equalsIgnoreCase("ya")){
            main(null);
        } else if(lanjut.equalsIgnoreCase("tidak")) {
            System.out.println("Tengkyuu, have a nice day :)");
        } else {
            System.out.println("Input invalid");
            main(null);
        }
    }

}
