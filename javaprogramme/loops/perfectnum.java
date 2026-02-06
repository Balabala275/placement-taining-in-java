package loops;

import java.util.Scanner;

public class perfectnum {
    public static void main(String args[]){
        int n,i,sum=0;
        Scanner obj=new Scanner(System.in);
        n=obj.nextInt();
        for(i=1;i<=n/2;i++){
            if(n%i==0){
                sum=sum+i;
            }
        }
        if(sum==n){
            System.out.print("perfect number ");

        }else{
            System.out.println("not a perfect number");
        }
        obj.close();
    }
    
}
