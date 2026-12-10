import java.util.*;
import java.util.function.*;
import java.util.stream.*;
public class FunInter {
    public static void main(String[] args) {
        List<Integer> salaries =Arrays.asList(25000, 40000, 55000, 30000, 75000, 60000);
        Predicate<Integer> p=s->s >= 40000;
        List<Integer> Result=salaries.stream().filter(p).map(n->(int)(n*1.10)).sorted(Collections.reverseOrder()).collect(Collectors.toList());
        System.out.println(Result);

    }
    
}
