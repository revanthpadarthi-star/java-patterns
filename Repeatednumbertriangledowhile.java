import java.util.Scanner;
public class Repeatednumbertriangledowhile {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("n");
        short n = s.nextShort();
        for (short i = 1; i <= n; i++) {
            
            short j = 1;
            do {
                
                System.out.print(i);
                
                
                j++;
            } while (j <= i);
                
            
            
            System.out.println();
           
        
            
        


        s.close();
    }
    
}
}
