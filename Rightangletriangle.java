import java.util.Scanner;
public class Rightangletriangle{
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("n");
        short n = s.nextShort();
        for (short i = 1; i <= n; i++) {
            for (short j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }




        s.close();
    }
}