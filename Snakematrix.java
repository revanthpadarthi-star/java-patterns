import java.util.Scanner;
public class Snakematrix {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("n");
        short n = s.nextShort();
        int m = 0;
        int l =3;

        for (short i = 1;i<=n;i++){
            l=l+m+1;
            
            for(short j = 1 ; j<=n;j++){
                
                if(i%2==1 && i==1){
                    m++;
                    System.out.print(m+" ");
                }else if(i%2==0 && i==2){
                    l--;
                    System.out.print(l+" "); 
                }
                else if (i%2==1 && i>1 && i!=1){
                    l=l-2;
                    l++;
                    System.out.print(l+" ");
                    
                }
                else if(i%2==0 || i>2){

                }
            }
            System.out.println();
        }
        
    }
    
}
