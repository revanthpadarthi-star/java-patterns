import java.util.Scanner;
public class Snakematrix {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("n");
        short n = s.nextShort();
        int m = 1;
        for (short i = 1;i<=n;i++){
            int arr[]=new int[n];
            for (int j = 1;j<=n;j++){
                arr[j-1] = m++;
            }
            if (i%2!=0){
                for (int j =1;j<=n;j++){
                    System.out.print(arr[j-1]+" ");
                }
            }else{
                for(int j = n;j>=1;j--){
                    System.out.print(arr[j-1]+" ");
                }
            }
           
            System.out.println();
        }
        
        
    }
    
}
