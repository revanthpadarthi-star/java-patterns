import java.util.Scanner;
public class Snakematrix {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("n");
        short n = s.nextShort();
        short m = 1;
        int k = 0;
        for (short i = 1;i<=n;i++){
            for(short j = 1 ; j<=n;j++){
                if(i%2==1){
                    System.out.print(m+" ");
                    m++;
                }
                else if(i%2==0){
                    k=m+4-1;
                    System.out.print(k+" ");
                    k--;
                    
                }
                
            }
            System.out.println();
        }
        
    }
    
}
