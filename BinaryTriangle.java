import java.util.Scanner;
public class BinaryTriangle {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("n");
        short n = s.nextShort();
        for( short i = 1 ; i<=n;i++){
            short k =0;
            short l=1;
            for(short j = 1;j<=i;j++){
                if ((i+j)%2==0){
                System.out.print("1");
                }else{
                    System.out.print("0");
                }
            }
            System.out.println();
        }

        
    }
    
}
