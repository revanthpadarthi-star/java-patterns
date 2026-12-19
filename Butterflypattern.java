import java.util.Scanner;
public class Butterflypattern {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("n");
        short n = s.nextShort();
        for(short i = 1;i<=n;i++){
            for (short j = 1;j<=i;j++){
                System.out.print("*");
            }
            for(short j = 1 ; j<=n-i;j++){
                System.out.print(" ");

            }
            for(short j = 1 ; j<=n-i;j++){
                System.out.print(" ");

            }
            for(short j = 1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(short i = 1;i<=n-1;i++){
            for (short j = 1;j<=n-i;j++){
                System.out.print("*");
            }
            for(short j = 1 ; j<=i;j++){
                System.out.print(" ");

            }
            for(short j = 1 ; j<=i;j++){
                System.out.print(" ");

            }
            for(short j = 1;j<=n-i;j++){
                System.out.print("*");
            }
            System.out.println();
        }

    }
    
}
