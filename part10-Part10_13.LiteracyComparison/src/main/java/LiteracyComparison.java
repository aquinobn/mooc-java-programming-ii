
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class LiteracyComparison {

    public static void main(String[] args) {
        List<String> list = new ArrayList<>();

        list = read("literacy.csv");

        list.stream().forEach(s -> System.out.println(s));

    }

    public static List<String> read(String file) {        
        try {
            return Files.lines(Paths.get(file))
                .map(s -> s.split(","))
                .filter(parts -> parts.length == 6)
                .sorted((part1, part2) -> {

                    double rate1 = Double.parseDouble(part1[5]);
                    double rate2 = Double.parseDouble(part2[5]);
                    return Double.compare(rate1, rate2);
                })
                .map(part -> {

                    String gender = part[2].trim().replace(" (%)", "");
                    return part[3].trim() + " (" + part[4].trim() + "), " + gender + ", " + part[5].trim();
                })
                .collect(Collectors.toList());
        } catch (Exception e) {
            System.out.println("Error al leer o procesar el archivo: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
