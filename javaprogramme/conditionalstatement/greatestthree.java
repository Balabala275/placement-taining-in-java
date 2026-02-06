package conditionalstatement;
import java.util.Scanner;

public class greatestthree {
    public static void main(String[] args) {
        
    
    int a,b,c;
        Scanner obj=new Scanner(System.in);
        System.out.println("enetr number one:");
        a =obj.nextInt();
         System.out.println("enetr number two:");
        b=obj.nextInt();
         System.out.println("enetr number three:");
        c=obj.nextInt();

        if(a>b && a>c){
            System.out.println(a+" is greater");
        }else if(b>c){
             System.out.println(b+" is greater");

        }else{
             System.out.println(c+" is greater");
        }
        obj.close();
    }
    
}
