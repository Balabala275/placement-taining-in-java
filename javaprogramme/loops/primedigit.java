package loops;

import java.util.Scanner;
public class primedigit {
    public static void main(String[] args) {
        int n,c=0,d;
        Scanner obj=new Scanner(System.in); 
       n=obj.nextInt();
     while(n!=0){
        d=n%10;

        if(d==2 || d==3 || d==5 || d==7){
            c++;
        }

        n=n/10;
     }
     System.out.println(c);
     obj.close();
        
    }

}
