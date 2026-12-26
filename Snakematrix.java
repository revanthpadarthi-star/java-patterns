import java.util.Scanner;
public class Snakematrix {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("n");
        short n = s.nextShort();
        int m = 0;
        int l =0;
        for (short i = 1;i<=n;i++){
            if(i%2==1){
            for(short j = 1 ; j<=n;j++){
                    m++;
                    System.out.print(m+" ");
                    if(i>1){
                        m=m+3;
                        m++;
                        System.out.print(m+" ");
                        

                    }
                    
                    
                }
            }
            else if(i%2==0){
                l = m+5;
                for(short j=1;j<=n;j++){
                    
                    l--;
                    System.out.print(l+" ");
                    
                    
                    
                }
                
            }
            System.out.println();
        }
        
    }
    
}
