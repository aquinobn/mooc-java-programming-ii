import java.util.Map;
import java.util.HashMap;

public class Abbreviations {    

    private Map<String, String> abbreviations;

    public Abbreviations() {             
        this.abbreviations = new HashMap<String, String>();       
    }

    public void addAbbreviation(String key, String explanation) {
        if (key == null) {
            key = "";
        }
        if (explanation== null) {
            explanation = "";
        }        
        abbreviations.put(sanitizeKey(key), explanation);
    }

    public boolean hasAbbreviation(String key) {        
        return abbreviations.containsKey(sanitizeKey(key));
    }

    public String findExplanationFor(String key) {        
        return abbreviations.get(sanitizeKey(key));
    }
    
    private String sanitizeKey(String key) {
        return AbbreviationHelper.sanitizeString(key);
    }
}
