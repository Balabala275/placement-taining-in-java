package conditionalstatement;
import java.util.Scanner;

public class Divisible {
    public static void main(String[] args) {
    int num;
    Scanner obj=new  Scanner(System.in);
    num = obj.nextInt();
    if(num%3==0){
        System.out.println("divisible by 3");

    }else{
        System.out.println("not divisible by 3");
    }
        obj.close();
    }
    
}
