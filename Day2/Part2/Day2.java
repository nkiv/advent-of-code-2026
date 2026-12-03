package Day2.Part2;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Comparator;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Day2 {
    public static void main(String[] args) {
        File input = new File("input.txt");
        char[] track = new char[] { 'r', 'o', 'y', 'g', 'b', 'v' };
        String route = "";
        String order = "rvbgyo";
        try (Scanner scan = new Scanner(input)) {
            route = scan.nextLine();
        } catch (FileNotFoundException e) {
            System.err.println("File Not Found!");
            e.printStackTrace();
        }

        System.out.printf("The first five stops INITALLY are: %.5s", route);
        System.out.println();

        String sorted = route.chars() // IntStream of char codes
                .mapToObj(c -> (char) c) // Stream<Character>
                .sorted(Comparator.comparingInt(c -> order.indexOf(c))) // sort by rank
                .map(String::valueOf) // Stream<String>
                .collect(Collectors.joining());

        System.out.printf("The first five stops AFTER are: %.5s", sorted);
        System.out.println();

        int distance = 0;
        int count = 0;
        while (count < route.length()) {
            // System.out.println("Current stop: " + track[distance % 6]);
            // System.out.println("Current Target: " + route.charAt(count));
            distance++;
            if (track[distance % 6] == sorted.charAt(count)) {
                count++;
                // System.out.println("------We are at the current stop, count is: " + count);
            }
            // System.out.println("------Current Distance Traveled-------------: " +
            // distance);
        }
        System.out.println("We traveled " + distance + " units.");
        System.out.println("Count is: " + count);

    }
}
