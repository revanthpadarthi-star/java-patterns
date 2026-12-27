import java.util.Scanner;
public class Snakematrix {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("n");
        short n = s.nextShort();
        int m = 0;
        int l =4;
        for (short i = 1;i<=n;i++){
            
            for(short j = 1 ; j<=n;j++){
                if(i%2==1 || i==1){
                    m++;
                    System.out.print(m+" ");
                }else if (i%2==1 || i>1){
                    l=m;
                    l++;
                    System.out.print(l+" ");
                }
                else if(i%2==0 || i==2){
                    l=l+m;
                    l--;
                    System.out.print(l+" "); 
                }else if(i%2==0 || i>2){

                }
            }
            System.out.println();
        }
        
    }
    
}
