package pl.edu.wszib.java.strumienie;

import java.util.List;
import java.util.Optional;

public class Optionale {
    static void main() {
        Optional<String> nameBox = findName("Adam");

        /*if(nameBox.isPresent()) {
            String name = nameBox.get();
            name = name.toUpperCase();
            System.out.println(name);
        } else {
            System.out.println("Brak imienia");
        }*/

        String name2 =
                nameBox.orElseGet(Optionale::imieZastepcze);

        System.out.println(name2);

        nameBox.ifPresent(System.out::println);

        nameBox.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Brak imienia")
        );

        /*String x = nameBox.orElse("Brak imienia");

        if(nameBox.isPresent()) {
            String w = nameBox.get();
        } else {
            String w = "Brak imienia";
        }*/
    }

    public static Optional<String> findName(String s) {
        List<String> names = List.of("Jan", "Adam", "Ewa", "Kasia", "Marek");

        for (String name : names) {
            if (name.equals(s)) {
                return Optional.of(name);
            }
        }
        return Optional.empty();
    }

    public static String imieZastepcze() {
        return "Cos";
    }

    public static void printName(String s) {
        System.out.println(s);
    }
}
