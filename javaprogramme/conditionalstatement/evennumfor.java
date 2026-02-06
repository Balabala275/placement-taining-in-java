package conditionalstatement;
import java.util.Scanner;
public class evennumfor {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int num=obj.nextInt();
        int count=obj.nextInt();
        for(int i=num;i<=count;i++){
            if(i%2==0){
                System.out.println(i);
            }
        }
        obj.close();
    }
    
}
