import java.util.*;
class Student {
    int rollNo;
    String name;
    int size=5;
    int []marks=new int[size];
    public Student(int r,String n)
    {
        this.rollNo=r;
        this.name=n;
    }
    public double calculateAverage()
    {
        double sum=0;
        for(int i=0;i<size;i++)
        {
            sum+=marks[i];
        }
        double avg=sum/size;
        return avg;
    }
    public char calculateGrade(double a)
    {
        if(a>=90)
        {
            return 'A';
        }
        else if(a>=75)
        {
            return 'B';
        }
        else if(a>=60)
        {
            return 'C';
        }
        else
        {
            return 'D';
        }
    }
    public void displayDetails()
    {
        System.out.println("rollNo: "+ rollNo);
        System.out.println("name: "+ name);
        System.out.println("average: "+ calculateAverage());
        System.out.println("grade: "+ calculateGrade(calculateAverage()));
    } 
}
public class Mainclass
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt();
        sc.nextLine();
        String n=sc.nextLine();
        Student s=new Student(r,n);
        for(int i=0;i<s.size;i++)
        {
            s.marks[i]=sc.nextInt();
        }
        s.displayDetails();
        
    }
}
