package loops;
import java.util.Scanner;
public class factors {
    public static void main(String[] args) {
        int num,i;
        Scanner obj=new Scanner(System.in);
        num=obj.nextInt();
        for(i=1;i<=num;i++){
            if(num%i==0){
                System.out.println(i);
            }
        }
        obj.close();
    }
    
}
