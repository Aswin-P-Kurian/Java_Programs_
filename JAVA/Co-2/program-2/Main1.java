public class Main1 {
    public static void main(String[] args) {
        String input = "   Hello, Java World!   ";
        
        // 1. Trim and reverse the string
        String trimmedInput = input.trim();
        String reversedString = new StringBuilder(trimmedInput).reverse().toString();
        System.out.println("Reversed String: " + reversedString);
        
        // 2. Convert to uppercase
        String uppercaseString = input.toUpperCase();
        System.out.println("Uppercase String: " + uppercaseString);
        
        // 3. Convert to lowercase
        String lowercaseString = input.toLowerCase();
        System.out.println("Lowercase String: " + lowercaseString);
        
        // 4. Replace "Java" with "Python"
        String replacedString = input.replace("Java", "Python");
        System.out.println("Replaced String: " + replacedString);
        
        // 5. Count occurrences of 'o'
        int occurrencesOfO = input.length() - input.replace("o", "").length();
        System.out.println("Occurrences of 'o': " + occurrencesOfO);
        
        // 6. Trim whitespaces
        System.out.println("Trimmed String: '" + trimmedInput + "'");
        
        // 7. Split the string and print each word
        String[] splitString = input.split(" ");
        System.out.println("Split String: ");
        for (String word : splitString) {
            System.out.println(word);
        }
        
        // 8. Check if the string contains "Java"
        boolean containsJava = input.contains("Java");
        System.out.println("Contains 'Java': " + containsJava);
    }
}
