import java.util.Scanner;
public class Cyclicnumbermatrix {
    public static void main(String[] args) {
        Scanner s = new Scanner(System .in);
        System.out.println("n");
        short n = s.nextShort();
        
        for (short i = 1 ;i<=n;i++){
           
            for(short j = 1;j<=n;j++){
                short m =1;
                if (m==j){
                System.out.print(m+" ");
                m++;
                }  else if(m==j){
                    m++;
                    System.out.print(m+" ");
                } 
            }
        System.out.println();
        
        }
    
}}

