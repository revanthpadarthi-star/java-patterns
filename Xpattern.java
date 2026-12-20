import java.util.Scanner;
public class Xpattern {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("n");
        short n = s.nextShort();
        for(short i =1;i<=n;i++){
            for(short j = 1;j<=i-1;j++){
                System.out.print(" ");
              
            }
            for(short j = 1;j<=2*(n-i)+1;j++){
                if(j==1 || j==2*(n-i)+1){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }

            }
            
            System.out.println();
        }
        for(short i = 1;i<=n-1;i++){
            for (short j = 1;j<=n-i-1;j++){
                System.out.print(" ");
            }
            for(short j = 1;j<=2*i+1;j++){
                if(j==1 || j==2*i+1){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        s.close();
        
    }
    
}
