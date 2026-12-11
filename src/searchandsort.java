import java.util.*;
public class searchandsort
{
    public static void main(String[] args) {
        int[] arr = {45, 12, 78, 34, 89, 23, 56};
        Arrays.sort(arr);
        int t=56;
        int l=0,h=arr.length-1;
        boolean f=false;
        while(l<=h)
        {
            int mid=l+(h-l)/2;
            if(t == arr[mid])
            {
                f=true;
                System.out.println("Sorted Array: "+Arrays.toString(arr));
                System.out.println("Target Index: "+mid);
                break;
            }
            else if(t < arr[mid])
            {
                h=mid-1;
            }
            else if(t > arr[mid])
            {
                l=mid+1;
            }
        }
        if(!f)
        {
            System.out.println("Target Index: "+"-1");
        }

    }
}