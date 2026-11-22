package model;
import java.util.HashMap;

public class Dictionary {
    private HashMap<String, String> dictionary;

    public Dictionary() {
        dictionary = new HashMap<>();
    }

    // add word and meaning
    public void addWord(String word, String meaning) {
        dictionary.put(word.trim().toLowerCase(), meaning.trim());
    }

    // get meaning of a word
    public String getMeaning(String word) {
        return dictionary.get(word.trim().toLowerCase());
    }


    
}
