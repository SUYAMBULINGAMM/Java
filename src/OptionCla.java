import java.util.*;
import java.util.stream.*;
public class OptionCla {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Arun", "Bala", "Kumar", "Kijay");
        System.out.println(names.stream().filter(n->n.startsWith("S")).findFirst().orElse("Employee not found"));
    }
    
}
