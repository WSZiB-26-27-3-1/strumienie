package pl.edu.wszib.java.strumienie;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Zadanie1 {
    //mam listę liczb całkowitych,
    // chcę z niej wyciągnąć tylko liczby parzyste
    // i je posortować rosnąco i usunąć duplikaty.
    //Chce mieć tylko liczby między 3 i 10
    static void main() {
        List<Integer> list =
                List.of(1,2,3,4,7,5,4,6,7,8,9,6,10,11,12,0);

        /*Set<Integer> result = new TreeSet<>();
        for(Integer element : list) {
            if(element % 2 == 0 && element >= 3 && element <= 10) {
                result.add(element);
            }
        }

        System.out.println(result);*/

        List<Integer> result = list.stream()
                .filter(x -> x >= 3)
                .filter(x -> x <= 10)
                .filter(x -> x % 2 == 0)
                .distinct()
                .sorted()
                .toList();

        System.out.println(result);
    }
}
