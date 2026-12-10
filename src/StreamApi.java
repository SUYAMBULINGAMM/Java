import java.util.*;
import java.util.stream.*;
public class StreamApi {
    public static void main(String[] args) {
        List<Integer> nums=Arrays.asList(5,2,8,2,4,7,8,3);
        List<Integer> result=nums.stream().filter(n->n%2==0).map(n->n*n).sorted().distinct().collect(Collectors.toList()); 
        System.out.println(result);
    }
}
