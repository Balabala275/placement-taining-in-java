package loops;
import java.util.Scanner;

public class oddevencount {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int num=obj.nextInt();
        int even=0;
        int odd=0;
            for(int i=0;i<num;i++){
               
                    if(i%2==0){
                        even++;
                    }else{
                        odd++;
                    }
                
            }
        System.out.println("even count="+even);
        System.out.println("odd count="+odd);
        obj.close();
    }
    
}
