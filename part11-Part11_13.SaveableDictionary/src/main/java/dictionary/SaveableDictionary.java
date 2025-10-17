package dictionary;

import java.util.Map;
import java.util.Scanner;
import java.io.PrintWriter;
import java.nio.file.Paths;
import java.util.HashMap;

public class SaveableDictionary {

    private Map<String, String> finDiccionary;
    private Map<String, String> engDiccionary;
    private String file;

    public SaveableDictionary() {
		this.finDiccionary = new HashMap<>();
		this.engDiccionary = new HashMap<>();
		this.file = null;
	}

    public SaveableDictionary(String file) {
        this.finDiccionary = new HashMap<>();
        this.engDiccionary = new HashMap<>();
        this.file = file;
    }

    public void add(String words, String translation) {
        if (finDiccionary.containsKey(words)) {
            return;
        }
        finDiccionary.put(words, translation);
        engDiccionary.put(translation, words);
    }

    public String translate(String word) {
        // Busco en el diccionario Finlandés a Inglés
        if (finDiccionary.containsKey(word)) {
            return finDiccionary.get(word);
        }
        // Busco en el diccionario Inglés a Finlandés
        if (engDiccionary.containsKey(word)) {
            return engDiccionary.get(word);
        }

        return null;
    }

    public void delete(String word) {
        // remove from Finnish->English if present
        if (finDiccionary.containsKey(word)) {
            String translation = finDiccionary.remove(word);
            if (translation != null) {
                engDiccionary.remove(translation);
            }
            return;
        }
        // remove from English->Finnish if present
        if (engDiccionary.containsKey(word)) {
            String translation = engDiccionary.remove(word);
            if (translation != null) {
                finDiccionary.remove(translation);
            }
        }
    }

    public boolean load() {
        try (Scanner fileReader = new Scanner(Paths.get(file))) {

            while (fileReader.hasNextLine()) {
                String line = fileReader.nextLine();
                String[] parts = line.split(":");
                if (parts.length == 2) {
                    this.add(parts[0], parts[1]);
                }
            }

            return true;

        } catch (Exception e) {
            return false;
        }
    }

    public boolean save() {
        if (this.file == null) {
            return false;
        }

        try (PrintWriter writer = new PrintWriter(this.file)) {
            for (Map.Entry<String, String> entry : finDiccionary.entrySet()) {
                writer.println(entry.getKey() + ":" + entry.getValue());
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
