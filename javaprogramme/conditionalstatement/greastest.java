package conditionalstatement;
import java.util.Scanner;

public class greastest {
    public static void main(String[] args) {
        int number1,number2;
        Scanner obj=new Scanner(System.in);
        System.out.println("enetr number one:");
        number1 =obj.nextInt();
         System.out.println("enetr number two:");
        number2 =obj.nextInt();

        if(number1>number2){
            System.out.println(number1+"is greater");
        }else{
             System.out.println(number2+"is greater");

        }
        obj.close();
    }
}
