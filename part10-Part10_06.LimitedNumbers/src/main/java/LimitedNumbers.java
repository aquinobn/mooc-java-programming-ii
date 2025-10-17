
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LimitedNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Integer> values = new ArrayList<>();

        while (true) {
            String input = scanner.nextLine();
            Integer value = 0;
            try {
                value = Integer.parseInt(input);
            } catch (Exception e) {
                System.out.println("ERROR: Not a number!!");
                continue;
            }
            if (value < 0) {
                break;
            }
            values.add(value);            
        }

        values.stream().filter(s -> s >= 1 && s <= 5).forEach(s -> System.out.println(s));
    }
}
