package loops;
import java.util.Scanner;

public class factorial {
    public static void main(String[] args) {
        int num,i,fact=1;
        Scanner obj=new Scanner(System.in);
        num=obj.nextInt();
        for(i=1;i<=num;i++){
            fact*=i;      
          }
          System.out.println("factorial="+fact);
          obj.close();
    }
    
}
