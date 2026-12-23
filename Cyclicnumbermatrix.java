import java.util.Scanner;
public class Cyclicnumbermatrix {
    public static void main(String[] args) {
        Scanner s = new Scanner(System .in);
        System.out.println("n");
        short n = s.nextShort();
        
        for (short i = 1 ;i<=n;i++){
           short m = 1;
            for(short j = 1;j<=n;j++){
               if(i==1 ){
               System.out.print(m+" ");
               m++;
               }
               else if(i==2){
                
                if(j==4){
                    System.out.print(m-3);
                  
                }else{
                m++;
                System.out.print(m+" ");
                }   
               }
               else if(i==3){
                if(j==3 || j==4){
                    System.out.print(m+" ");
                    m++;
                }else{
                    if(j==2){
                        System.out.print(4+" ");
                    }else{
                    System.out.print(i+" ");
                    
                    }
                }
               }
               else{
                if(j==1){
                    System.out.print(4+" ");
                }else{
                    System.out.print(m+" ");
                    m++;
                }
               }
               

            }
        System.out.println();
        
        }
    
}}

