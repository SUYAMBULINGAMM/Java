import java.util.*;
public class mapfirst {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        boolean f=false;
        HashMap<Character , Integer> h=new HashMap<>();
        for(int i=0;i<s.length();i++)
        {
            h.put(s.charAt(i),h.getOrDefault(s.charAt(i),0)+1);
        }
        for(int i=0;i<s.length();i++){
            if(h.get(s.charAt(i)) == 1)
            {
                f=true;
                System.out.println(s.charAt(i));
                break;
            }
        }
        if(!f)
        {
            System.out.print("-1");
        }


    }
}
