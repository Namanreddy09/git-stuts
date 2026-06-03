import java.util.*;

public class SecondLargestValue{
    public static void main (String[] a){
        List<Integer> l= Arrays.asList(2,4,5,1,10,23);
          
        Integer result=l.stream()
        .sorted(Comparator.comparing(Integer::intValue).reversed())
        .skip(1)
        .findFirst()
        .orElse(null);

        
    }
}