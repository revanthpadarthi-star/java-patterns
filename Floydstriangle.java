import java.util.Scanner;

public class Floydstriangle {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("n");
        short n = s.nextShort();
        short m=1;
        for (short i = 1; i <= n; i++) {
            for (short j = 1; j <= i; j++) {
                System.out.print(m);
                m++;
            }
            System.out.println();
        }




        s.close();
    }
    
}
