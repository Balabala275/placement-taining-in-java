package testquestion;
public class SalaryCalculator {
    public static void main(String[] args) {
       
        double basicSalary = 10000.0;

       
        double hraPercent = 20.0; 
        double daPercent = 10.0;  
        double pfPercent = 12.0;  

   
        double hra = (hraPercent / 100) * basicSalary;
        double da = (daPercent / 100) * basicSalary;
        double pf = (pfPercent / 100) * basicSalary;

   
        double netSalary = (basicSalary + hra + da) - pf;

     
        System.out.println("Basic salary=" + (int)basicSalary);
        System.out.printf("Net salary:%.2f\n", netSalary);
    }
}
