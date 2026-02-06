package conditionalstatement;
import java.util.Scanner;

public class days {
     public static void main(String[] args) {
        int num;
        Scanner obj=new Scanner(System.in);
        System.out.println("enter your option");
        num=obj.nextInt();
        switch(num){
            case 1:
                System.out.println("sunday");
                break;
            case 2:
                System.out.println("monday");
                break;
            case 3:
                System.out.println("tuesday");
                break;
             case 4:
                System.out.println("wednesday");
                break;

             case 5:
                System.out.println("thursday");
                break;
             case 6:
                System.out.println("friday");
                break;
             case 7:
                System.out.println("saturday");
                break;
            default:
                System.out.println( "INVALID OPTION");
        }

obj.close();
      }
    
}
