import java.util.*;
public class nonrepeatingfirstchar {
    public static void main(String []args)
    {
        boolean f=false;
        char fin=' ';
        String str="aabbcc";
        HashMap<Character,Integer> h=new HashMap<>();
        for(int i=0;i<str.length();i++)
        {
            h.put(str.charAt(i),h.getOrDefault(str.charAt(i),0)+1);
        }
        for(Map.Entry<Character,Integer> entry:h.entrySet())
        {
            if(entry.getValue() == 1)
            {
                f=true;
                fin=entry.getKey();
                break;
            }
        }
        if(f)
        {
            System.out.print(fin);
        }
        else
        {
            System.out.print("No");
        }

    }
}
