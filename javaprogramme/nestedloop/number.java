package nestedloop;
import java.util.Scanner;
public class number {
    public static void main(String args[]){
        int n,i,j;
        Scanner obj=new Scanner(System.in);
        n=obj.nextInt();
        for(i=0;i<=n;i++){
            for(j=0;j<=n;j++){
                System.out.println(i+" "+j);
            }
        }
        obj.close();
    }
    
}
