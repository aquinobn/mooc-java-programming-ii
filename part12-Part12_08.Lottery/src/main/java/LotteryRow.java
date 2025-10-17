
import java.util.ArrayList;
import java.util.Random;

public class LotteryRow {

    private ArrayList<Integer> numbers;

    public LotteryRow() {
        // Draw the numbers when the LotteryRow is created
        this.randomizeNumbers();
    }

    public ArrayList<Integer> numbers() {
        return this.numbers;
    }

    public void randomizeNumbers() {
        // Initialize the list for numbers
        this.numbers = new ArrayList<>();
        // Implement the random number generation here
        // the method containsNumber is probably useful
        for (int index = 0; index < 7; index++) {

            while (true) {
                int randomNum = new Random().nextInt(40) + 1;
                if (containsNumber(randomNum)) {
                    continue;
                }                
                numbers.add(randomNum);
                break;
            }
            
        }
    }

    public boolean containsNumber(int number) {
        // Check here whether the number is among the drawn numbers
        if (number < 0 || number > 40 ) {
            return false;
        }
        if (numbers.contains(number)) {
            return true;
        }
        return false;
    }
}

