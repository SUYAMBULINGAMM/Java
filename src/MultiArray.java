import java.util.*;
public class MultiArray {
    public static void main(String[] args) {
       int[][] arr = {
                            {1, 2, 3},
                            {4, 5, 6},
                            {7, 8, 9},
                        }; 
        List<Integer> rows=new ArrayList<>();
        List<Integer> col=new ArrayList<>();
        int r1=0,c1=0,d=0;
        for(int r=0;r<arr[0].length;r++)
        {
            for(int c=0;c<arr.length;c++)
            {
                if(r == c)
                {
                    d+=arr[r][c];
                }
                r1+=arr[r][c];
                c1+=arr[c][r];
            }
            rows.add(r1);
            col.add(c1);
            r1=0;
            c1=0;
        }
        for(int i=0;i<rows.size();i++)
        {
            System.out.println("Row "+(i+1)+" Sum: "+rows.get(i));
        }
        for(int i=0;i<col.size();i++)
        {
            System.out.println("Column "+(i+1)+" Sum: "+col.get(i));
        }
        System.out.println("Diagonal Sum: "+d);
    }
}
