package pl.edu.wszib.java.strumienie;

import java.util.List;

public class Zadanie2 {
    // mam liste stringow
    // chcę z tej listy policzyć średnią długość stringów
    // ale tylko takich które nie zawierają kopek ani przecinków
    // zawierają tylko małe litery
    // spacje są usunięte
    static void main() {

        List<String> list = List.of(
                "ala ma kota",
                "kot, ma ale",
                "ala ma psagh",
                "ala ma kota i psa",
                "ala ma kota i psa, ale nie ma myszy",
                "Afgsdfgsdfg",
                "Affgsdfg.sdfgsd.dsfg",
                "adfgsdf sdfgsdfg,sdfgds",
                "adfgsdf sdfgsdfg.sdfgds",
                "SdfgsdDSFG",
                "ASDFSDF asfdgdsfg");


        /*int sum = 0;
        int count = 0;
        for (String element : list) {
            if(element.contains(".") || element.contains(",")) {
                continue;
            }

            if(!element.equals(element.toLowerCase())) {
                continue;
            }

            String withoutSpaces = element.replace(" ", "");
            sum = sum + withoutSpaces.length();
            count++;
        }

        double avg = (double) sum / count;

        System.out.println(avg);*/

        list.stream()
                .filter(s -> !s.contains("."))
                .filter(s -> !s.contains(","))
                .filter(s -> s.equals(s.toLowerCase()))
                .map(s -> s.replace(" ", ""))
                .mapToInt(String::length)
                .average()
                .ifPresent(System.out::println);

    }
}
