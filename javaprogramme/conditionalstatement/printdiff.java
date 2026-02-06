package conditionalstatement;
import java.util.Scanner;

public class printdiff {
    public static void main(String[] args) {
        int num;
        Scanner obj =new Scanner(System.in);
        num=obj.nextInt();
        if(num%3==0 &&num%5==0){
            System.out.println("hihello");
        }else if(num%3==0){
            System.out.println("hi");
        }else if(num%5==0){
            System.out.println("hello");
        }


        //optimaized code
        if(num%3==0){
            System.out.print("hi");
        }
        if(num%5==0){
            System.out.print("hello");
        }
        obj.close();
    }
    
}
