package pl.edu.wszib.java.strumienie;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class App {
    static void main() {
        List<Integer> list = List.of(1,2,3,0,4,5,0,1,15,6,7);


        /*Integer result = list.stream()
                .mapToInt(i -> i)
                .boxed()
                .toList();*/

        //System.out.println(result);
    }
}
