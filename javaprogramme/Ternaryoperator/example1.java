package Ternaryoperator;

import java.util.Scanner;

public class example1 {
    public static void main(String args[]){
        int a,b;
        Scanner obj=new Scanner(System.in);
        a=obj.nextInt();
        b=obj.nextInt();
        int max=(a>b)?a:b;
        System.out.println("The maximum number is "+max);
        obj.close();
    }
    
}
