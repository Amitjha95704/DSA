package javaeightfeature;

import java.util.*;
import java.util.stream.Collectors;

public class streamapi {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(15);
        list.add(20);
        list.add(25);

        // list.stream().filter(x->x>15).forEach(System.out::println);

        // list.stream().map(x -> x*x).forEach(System.out::println);

        // List<Integer> result =
        // list.stream().filter(x->x>15).map(x->x*2).collect(Collectors.toList());

        // System.out.println(result);

        long count = list.stream()
                .filter(x -> x > 20)
                .count();

        System.out.println(count);

        Optional<Integer> min = list.stream()
                .min(Integer::compare);

        System.out.println(min.get());

        Optional<Integer> max = list.stream()
                .max(Integer::compare);

        System.out.println(max.get());

        list.stream()
                .sorted()
                .forEach(System.out::println);

        list.stream()
                .sorted((a, b) -> b - a)
                .forEach(System.out::println);

        list.stream()
                .distinct()
                .forEach(System.out::println);

        List<String> names = Arrays.asList("java", "spring");

        names.stream()
                .map(x -> x.toUpperCase())
                .forEach(System.out::println);

        list.stream()
                .filter(x -> x % 2 == 0)
                .forEach(System.out::println);

        Optional<Integer> first = list.stream()
                .findFirst();

        System.out.println(first.get());

        boolean result = list.stream()
                .anyMatch(x -> x > 30);

        System.out.println(result);

        Map<Integer, List<Integer>> map = list.stream()
                .collect(Collectors.groupingBy(x -> x % 2));

        System.out.println(map);
    }
}
