import java.util.*;
public class hty {


    public static void main(String[] args){
       
    Scanner scan = new Scanner(System.in);     
      System.out.println("Enter the number :");
        int Salary  = scan.nextInt();
        int Age = scan.nextInt();

        if(Salary>=20000 && Age>=25){
             System.out.println("Loan Approved");
        }
         else{
            System.out.println("Loan Not Approved");
         }
        
    }
    
}
