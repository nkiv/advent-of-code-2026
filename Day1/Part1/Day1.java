package Day1.Part1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Day1 {

    public static void main(String[] args) {
        File input = new File("input.txt");
        HashMap<String, Integer> map = new HashMap<>();
        try (Scanner scan = new Scanner(input)) {
            while (scan.hasNextLine()) {
                String data = scan.nextLine();
                if (map.containsKey(data)) {
                    Integer count = (Integer) map.get(data);
                    map.replace(data, count + 1);
                } else {
                    map.put(data, 1);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        List<String> keys = map.entrySet().stream().sorted(Map.Entry.<String, Integer>comparingByValue()).limit(3)
                .map(Map.Entry::getKey).collect(Collectors.toList());
        System.out.println(keys);
        System.out.println();

        int answer = map.entrySet().stream().sorted(Map.Entry.<String, Integer>comparingByValue().reversed()).limit(3)
                .map(Map.Entry::getKey).mapToInt(Integer::parseInt).reduce(1, (a, b) -> a * b);
        System.out.println(answer);
    }
}