import java.util.ArrayList;
import java.util.HashMap;

public class DictionaryOfManyTranslations {

    private HashMap<String, ArrayList<String>> diccionary;

    public DictionaryOfManyTranslations() {
        this.diccionary = new HashMap<>();
    }

    public void add(String word, String translation) {
        diccionary.putIfAbsent(word, new ArrayList<>());

        ArrayList<String> translations = diccionary.get(word);

        if (!translations.contains(translation)) {
            translations.add(translation);
        }
    }

    public ArrayList<String> translate(String word) {
        return diccionary.getOrDefault(word, new ArrayList<>());
    }

    public void remove(String word) {
        diccionary.remove(word);
    }

}
