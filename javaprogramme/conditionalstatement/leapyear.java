package conditionalstatement;
import java.util.Scanner;
public class leapyear {
    public static void main(String[] args) {
        int year;
        Scanner obj=new Scanner(System.in);
        year=obj.nextInt();
        if(year%400==0 ||(year%4==0 && year%100!=0)){
            System.out.println("leap year");
        }else
            {
                System.out.println("not leap year");
            }
obj.close();
    }
    
}
