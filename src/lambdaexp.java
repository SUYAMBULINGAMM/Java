import java.util.*;
import java.util.function.*;
public class lambdaexp {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("arun", "bala", "kumar", "suresh", "vijay");
        List<String> Up=new ArrayList<>();
        Function<String , String > f=name->name.toUpperCase();
        Consumer<String> c=s->System.out.println(s);
        for(int i=0;i<names.size();i++)
        {
            Up.add(f.apply(names.get(i)));
            c.accept(Up.get(i));
        }
    }   
}
