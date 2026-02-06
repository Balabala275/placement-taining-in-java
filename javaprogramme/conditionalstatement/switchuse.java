package conditionalstatement;
import java.util.Scanner;

public class switchuse {
    public static void main(String[] args) {
        int num;
        Scanner obj=new Scanner(System.in);
        System.out.println("enter your option");
        num=obj.nextInt();
        switch(num){
            case 1:
                System.out.println("CSE");
                break;

            case 2:
                System.out.println("EEE");
                break;
            case 3:
                System.out.println("MECH");
                break;
            default:
                System.out.println( "INVALID OPTION");
        }
        obj.close();
        
    }
    
}
