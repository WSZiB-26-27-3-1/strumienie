package pl.edu.wszib.java.strumienie;

import java.util.List;

public class Zadanie3 {
    static void main() {
        List<Clinet> list = List.of(
                new Clinet("Jan", "Kowalski", "12345678901"),
                new Clinet("Anna", "Nowak", "23456789012"),
                new Clinet("Piotr", "Wiśniewski", "34567890123"),
                new Clinet("Katarzyna", "Wójcik", "45678901234"),
                new Clinet("Michał", "Kowalczyk", "56789012345"),
                new Clinet("Agnieszka", "Kamińska", "67890123456"),
                new Clinet("Tomasz", "Lewandowski", "78901234567"),
                new Clinet("Magdalena", "Zielińska", "89012345678"),
                new Clinet("Paweł", "Szymański", "90123456789"),
                new Clinet("Joanna", "Woźniak", "01234567890")
        );

        List<Clinet> x = list.stream()
                .peek(c -> c.setName("X"))
                .toList();

        System.out.println(x);

        System.out.println(list);
    }
}
