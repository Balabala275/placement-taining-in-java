package conditionalstatement;
import java.util.Scanner;

public class Findnum {
    public static void main(String[] args) {
         // check positive or zero or negative
    int num;
    Scanner obj=new Scanner(System.in);
    System.out.println("enter your number postive or zero or negative");
    num =obj.nextInt();
    if(num>=1){
        System.out.println("positive");
    }else if(num<0){
        System.out.println("negative");
    }else if(num==0){
          System.out.println("zero");
    }
    obj.close();
        
    }
   

    
}
