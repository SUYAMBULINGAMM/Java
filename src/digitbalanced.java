import java.util.*;
public class digitbalanced {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        char[] ch=s.toCharArray();
        if(ch.length % 2 != 0)
        {
            int mid=ch.length/2;
            //right sum
            int rs=0;
            for(int i=0;i<mid;i++)
            {
                rs+=ch[i]-'0';
            }
            //left sum
            int ls=0;
            for(int i=mid+1;i<ch.length;i++)
            {
                ls+=ch[i]-'0';
            }
            if(rs == ls)
            {
                System.out.println("Balanced");
            }
            else
            {
                System.out.println("Not Balanced");
            }
        }
        else
        {
            System.out.println("Not Balanced");
        }

    }
    
}
