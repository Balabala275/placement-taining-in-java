package loops;

import java.util.Scanner;

public class reversedigit {
    public static void main(String[] args) {
        int n,ans=0;
        Scanner obj=new Scanner(System.in); 
        n=obj.nextInt();
        while(n!=0){
            int d=n%10;
            ans=ans*10+d;
            n=n/10;
        }
        System.out.println(ans+" ");
        obj.close();
    }
    
}
