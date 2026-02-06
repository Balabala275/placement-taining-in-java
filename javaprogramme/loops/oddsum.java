package loops;
import java.util.Scanner;

public class oddsum {
    public static void main(String[] args) {
        int num,i,sum=0;
        Scanner obj=new Scanner(System.in);
        num=obj.nextInt();
        for(i=0;i<=num;i++){
            if(i%2!=0){
                  sum=sum+i;
            }
        }
        obj.close();
    }
    
}
