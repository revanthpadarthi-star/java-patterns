import java.util.Scanner;
public class Snakematrix {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("n");
        short n = s.nextShort();
        int m = 4;

        

        for (short i = 1;i<=n;i++){
            
            for(short j = 1 ; j<=n;j++){
                
                if(i%2==1 && i==1){
                    
                    System.out.print(j+" ");
                }else if (i%2==1 && i>1 && i!=1){
                    
                    System.out.print(m+" ");



                    
                    // conditions 
                    
                }
                else if(i%2==0 && i==2){
                    
                    System.out.print(" "); 
                }
                
                else if(i%2==0 && i>2 && i!=2){
                   
                    System.out.print(" ");
                    

                }
            }
            System.out.println();
        }
        
        
    }
    
}
