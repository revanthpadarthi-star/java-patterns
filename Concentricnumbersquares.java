//Concentric number squares (for n = 4, the grid is 7×7)
import java.util.Scanner;
public class Concentricnumbersquares {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = 4;
        int m =2*n-1;
        
        for (short i =1;i<=m;i++){
            
            for(short j = 1;j<=m;j++){
                if ( i==1 || j==1 || j==m || i==m){
                    System.out.print(n+" ");

                }else{
                    System.out.print(" ");
                }

            }
                System.out.println();

        }
        
    }
    
}
