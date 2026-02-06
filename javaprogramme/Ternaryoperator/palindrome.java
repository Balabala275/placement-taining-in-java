package Ternaryoperator;

import java.util.Scanner;
public class palindrome {
    public static void main(String[] args) {
        int num,tem = 0,rev=0;
        Scanner obj=new Scanner(System.in);
        num=obj.nextInt();
        tem=num;
        while(num!=0){
            int d=num%10;
            rev=rev*10+d;
            num=num/10;
        }
        System.out.println((tem==rev)?"palimdrome":"not palindrome");
        obj.close();
    }
    
}
