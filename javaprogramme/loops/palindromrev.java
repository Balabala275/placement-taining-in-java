package loops;
import java.util.*;
public class palindromrev {
    public static void main(String[] args) {
         int n,tem=0,rev=0;
    Scanner obj=new Scanner(System.in);
    n=obj.nextInt();
    tem=n;
    while(n!=0){
        int d=n%10;
        rev=rev*10+d;
        n=n/10; 
    }
    if(tem==rev){
        System.out.println("palindrome");
    }else{
        System.out.println("not palindrome");
    }
    obj.close();
    }
   
    
}
