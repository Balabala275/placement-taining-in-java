package loops;
import java.util.Scanner;
public class naturalnum {
    public static void main(String args[]){
        int i=1,n;
      Scanner obj=new Scanner(System.in);
      n=obj.nextInt();
      while(i<=n){
        System.out.println(i+" ");
        i++;
      }
obj.close();
}    
    
}
