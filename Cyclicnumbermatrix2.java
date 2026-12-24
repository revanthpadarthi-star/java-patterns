import java.util.Scanner;
public class Cyclicnumbermatrix2 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("n");
        short n = s.nextShort();
        for (short i = 1; i<=n;i++){
            for (short j=1;j<=n;j++){
                System.out.print((i+j-2)%n+1+" ");
            }
            System.out.println();
        }
    }
    
}
