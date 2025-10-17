
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        // test your method here
        int[] numbers = { 3, -1, 8, 4 };

        System.out.println(sum(numbers, 0, 0, 0, 0));
        System.out.println(sum(numbers, 0, 0, 0, 10));
        System.out.println(sum(numbers, 0, 1, 0, 10));
        System.out.println(sum(numbers, 0, 1, -10, 10));
        System.out.println(sum(numbers, -1, 999, -10, 10));
    }

    public static int sum(int[] array, int fromWhere, int toWhere, int smallest, int largest) {
        fromWhere = (fromWhere < 0) ? 0 : fromWhere;
        toWhere = (toWhere > array.length) ? array.length : toWhere;
        if (fromWhere >= toWhere) {
            return 0;
        }
        return Arrays.stream(array)
                .skip(fromWhere) // Salto los elementos antes del inicio del rango
                .limit(toWhere - fromWhere) // Limito a la cantidad de elementos en el rango
                .filter(n -> n >= smallest && n <= largest) // Filtro por los valores smallest y largest
                .sum(); // Sumo los resultados
    }
}
