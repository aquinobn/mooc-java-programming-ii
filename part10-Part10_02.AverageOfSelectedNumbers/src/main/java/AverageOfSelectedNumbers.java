
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.IntPredicate;

public class AverageOfSelectedNumbers {

    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        // Write your program here
        System.out.println("Input numbers, type \"end\" to stop.");

        while (true) {
            String input = scanner.nextLine().toLowerCase();
            if (input.equals("end")) {
                break;
            }
            try {
                Integer number = Integer.parseInt(input);
                numbers.add(number);
            } catch (Exception e) {
                System.out.println("ERROR: Not a number!");
                continue;
            }
        }
        System.out.println("Print the average of the negative numbers or the positive numbers? (n/p)");
        String input = "";
        while (true) {
            input = scanner.nextLine().toLowerCase();
            if (input.equals("n") || input.equals("p")) {
                break;
            }
        }
        IntPredicate predicateFilter = s -> s > 0;
        String word = "positive";

        if (input.equals("n")) {
            predicateFilter = s -> s < 0;
            word = "negative";
        }

        System.out.println("Average of " + word + " numbers: " + numbers.stream()
                .mapToInt(s -> Integer.valueOf(s))
                .filter(predicateFilter)
                .average()
                .orElse(0.0));
    }
}
