import java.util.*;
public class sortrotatedarray {
    public static int search(int []a,int t)
    {
        int l=0,h=a.length-1;
        while(l<=h)
        {
            int mid = l+(h-l)/2;
            if(t == a[mid])
            {
                return mid;
            }
            if(a[l] <= a[mid])
            {
                if(t >= a[l] && t < a[mid])
                {
                    h=mid-1;
                }
                else
                {
                    l=mid+1;
                }
            }
            else
            {
                if(t > a[mid] && t <= a[h])
                {
                    l=mid+1;
                }
                else
                {
                    h=mid-1;
                }
            }
        }
        return -1;
        
    }
    public static void main(String[] args) {
        int[] arr={4, 5, 6, 7, 0, 1, 2};
        int target=0;
        System.out.println(search(arr,target));
    }
}
