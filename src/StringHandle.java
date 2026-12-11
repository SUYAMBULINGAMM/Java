import java.util.*;
public class StringHandle {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        HashMap<Character,Integer> h=new HashMap<>();
        for(int i=0;i<s.length();i++)
        {
            h.put(s.charAt(i),h.getOrDefault(s.charAt(i), 0)+1);
        }
        char c=' ';
        int Freq=0;
        for(char ch:s.toCharArray())
        {
            if(h.get(ch) > Freq)
            {
                Freq=h.get(ch);
                c=ch;
            }
        }
        System.out.println("Output: "+c);
        System.out.println("Frequency: "+Freq);
    }
}
