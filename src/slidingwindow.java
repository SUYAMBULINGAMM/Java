import java.util.*;
public class slidingwindow {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int []arr=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        int k=3;
        int count=0;
        for(int i=0;i<n-k;i+=3)
        {
            int f=arr[i];
            int s=arr[i+1];
            int t=arr[i+2];
            int sum=f+t;
            if(sum == s)
            {
                count++;
            }
        }
        System.out.print(count);
    }
}
