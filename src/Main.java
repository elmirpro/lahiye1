import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner screen = new Scanner(System.in);
        int a = 5;
        int b = 8;
        while(a != 0){
            System.out.print("Meblegi daxil edin:     ");
            a = screen.nextInt();
            if (a < 0){
                System.out.println("mebleg menfi(-) ola bilmez: ");
                System.out.println("tekrar cehd edin");
            }
            else {
                if (b - a >= 0){
                    b -= a;
                    System.out.println(a + "azn :Mebleg goturuldu");

                }
                else {
                    System.out.println(" Balansınızda kifayət qədər pul yoxdur!!!");
                }

            }
        }
        System.out.println(b);
    }
}
