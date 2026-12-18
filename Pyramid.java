import java.util.Scanner;

public class Pyramid {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("n");
        short n = s.nextShort();
        for (short i = 1; i <= n; i++) {
            for (short j = 1; j <=n - i; j++) {
                System.out.print(" ");
            }
            for (short j = 1; j <= i; j++) {
                System.out.print("*");
            }
            if(i==1){
                System.out.print(" ");
            }
            else{
                for (short j = 1; j <= i-1; j++) {
                    System.out.print("*");
                }
            }
            
            System.out.println();
        }




        s.close();
    }
    
}
