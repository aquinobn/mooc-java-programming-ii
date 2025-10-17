
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AverageOfNumbers {    
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        // Write your program here
        System.out.println("Input numbers, type \"end\" to stop.");       

        while (true) {
            String input = scanner.nextLine();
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
        System.out.println("average of the numbers: "+numbers.stream().mapToInt(s -> Integer.valueOf(s)).average().getAsDouble());
    }
}
