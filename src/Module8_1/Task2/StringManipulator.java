package Task2;

public class StringManipulator {

    // create 2 input strings and return
    public String concatenate(String str1, String str2) {
        return str1 + str2;
    }

    // return the length
    public int findLength(String str) {
        return str.length();
    }

    //convert the uppercase and return
    public String convertToUpperCase(String str) {
        return str.toUpperCase();
    }

    // convert the lowercase and return
    public String convertToLowerCase(String str) {
        return str.toLowerCase();
    }

    //check if contains the given substring and return
    public boolean containsSubstring(String str, String subStr) {
        return str.contains(subStr);
    }
}