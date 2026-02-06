package conditionalstatement;
import java.util.Scanner;

public class StudentMark {
    public static void main(String[] args) {
        int mark;
        Scanner obj=new Scanner(System.in);
        System.out.println("enter your mark");
        mark=obj.nextInt();
        if(mark>0 && mark<=34){
            System.out.println("fail");
        }else if(mark>=35 &&mark<=60){
            System.out.println("average");
        }else if(mark>=61 &&mark<=80){
            System.out.println("good");
        }else if(mark>=81 &&mark<=100){
            System.out.println("excellent");
        }else{
            System.out.println("invaild input");
        }
        obj.close();
    }
    
}
