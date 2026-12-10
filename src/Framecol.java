import java.util.*;
public class Framecol {
    public static void main(String[] args) {
        List<Integer> nums =Arrays.asList(10, 20, 10, 30, 20, 40, 50, 30);
        HashSet<Integer> un=new HashSet<>();
        for(int num:nums)
        {
            un.add(num);
        }
        ArrayList<Integer> list=new ArrayList<>(un);
        Collections.sort(list,Collections.reverseOrder());
        System.out.println(list);

    }
}
