package conditionalstatement;
 import java.util.*;
 class Votecheck{
     public static void main(String atgs[]){
        //vote check
        int age;
        Scanner obj=new Scanner(System.in);
        age=obj.nextInt();
        if(age>=18){
            System.out.println("Eligiable");
        }else{
            System.out.println("not eligiable");
        }
        obj.close();
    }
}

