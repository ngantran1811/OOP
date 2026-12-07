package Task1;

public class PalindromeChecker {

    public boolean isPalindrome(String str) {
        // remove spaces and punctuation, and convert letters to lowercase
        String cleaned = str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        // reverse the string using StringBuilder
        String reversed = new StringBuilder(cleaned).reverse().toString();

        // return true if the cleaned string matches its reversed version
        return cleaned.equals(reversed);
    }
}