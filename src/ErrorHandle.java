import java.util.*;
public class ErrorHandle {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int d=sc.nextInt();
        try
        {
           int r=n/d;
           System.out.println("Result: "+r); 
        }
        catch(ArithmeticException e)
        {
            System.out.println("Cannot divide by zero");
        }
        finally
        {
            System.out.println("Execution completed");
        }
    }
}
