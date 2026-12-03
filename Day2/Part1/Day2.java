package Day2.Part1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Day2 {
    public static void main(String[] args) {
        File input = new File("input.txt");
        char[] track = new char[] { 'r', 'o', 'y', 'g', 'b', 'v' };
        String route = "";
        try (Scanner scan = new Scanner(input)) {
            route = scan.nextLine();
        } catch (FileNotFoundException e) {
            System.err.println("File Not Found!");
            e.printStackTrace();
        }

        System.out.printf("The first five stops are: %.5s", route);
        System.out.println();

        int distance = 0;
        int count = 0;
        while (count < route.length()) {
            // System.out.println("Current stop: " + track[distance % 6]);
            // System.out.println("Current Target: " + route.charAt(count));
            distance++;
            if (track[distance % 6] == route.charAt(count)) {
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
