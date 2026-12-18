import java.util.Scanner;
public class Hollowsquare {
     public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("n");
        short n = s.nextShort();
        for (short i = 1; i <= n; i++) {
            for (short j = 1; j<=n; j++) {
                if(i==1 || i==n || j==1 || j==n){
                System.out.print("*"); }
                else{
                System.out.print(" "); }
            }
            System.out.println();
        }




        s.close();
    }
}
