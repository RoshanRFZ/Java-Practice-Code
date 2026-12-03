import java.util.*;
public class Loan_approval {


    public static void main(String[] args){
       
    Scanner scan = new Scanner(System.in);     
      System.out.println("Enter the Salary :");
        int Salary  = scan.nextInt();
      System.out.println("Enter the Age :");
        int Age = scan.nextInt();

    
        if(Salary>=20000 && Age>=25){
             System.out.println("Eligible for Loan Approved");
               System.out.println("Enter the Loan Amount :");   
                int Loan = scan.nextInt();
             if(Loan<=50000){
                  System.out.println("Loan Amount Approved");
             }
             else{
                 System.out.println("Loan Amount Not Approved");
             }
        }
         else{
            System.out.println("Loan Not Approved");
         }
        
    }
    
}
