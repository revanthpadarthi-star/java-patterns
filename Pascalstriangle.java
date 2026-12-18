import java.util.Scanner;
public class Pascalstriangle{
    public static void main(String args[]){
        Scanner s = new Scanner(System.in);
        System.out.println("n");
        short n = s.nextShort();
        for (short i = 1;i<=n;i++){
            for(short j = 1;j<=n-i;j++){
                System.out.print(" ");
            
            }
            for(short j=1;j<=2*i-1;j++){
                if( j==1|| j==2*i-1){
                    System.out.print("1");
                }
                else if( j==2 || j==2*i-2 ){
                    System.out.print(" ");
                }
                else if(j==3 || j==2*i-3){
                    System.out.print(i-1);
                }
                else if(j==4 || j==2*i-4){
                    System.out.print(" ");
                }else if(j==5 || j==2*i-5){
                    System.out.print(i+1);
                }
            }
            
            System.out.println();
        }

    }
}