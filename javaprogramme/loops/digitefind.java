package loops;

import java.util.Scanner;

public class digitefind {
    public static void main(String args[]){
        int n,c=0;
    Scanner obj=new Scanner(System.in);
    n=obj.nextInt();
    while(n!=0){
        c++;
        n=n/10;
    }
    System.out.println("The number of digits is "+c);
    obj.close();
    }
    
}
