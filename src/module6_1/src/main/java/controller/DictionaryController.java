package controller;
import model.Dictionary;


public class DictionaryController {
    private Dictionary dictionary;
    
    // set the dictionary
    public DictionaryController() {
        dictionary = new Dictionary();

        dictionary.addWord("omena", "apple");
        dictionary.addWord("banaani", "banana");
        dictionary.addWord("kissa", "cat");
        dictionary.addWord("koira", "dog");
    }

    // set the searching for word and non existing word
    public String searchWord(String word) {
        String meaning = dictionary.getMeaning(word);
        if (meaning != null) {
            return meaning;
        } else {
            return "Word not found in the dictionary.";
        }
    }

}
