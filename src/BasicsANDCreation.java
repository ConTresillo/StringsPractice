// BasicsANDCreation.java
// Training Arc 1: Basics & Creation
// Master Roshi’s Java Kame House Manual for Krillin

public class BasicsANDCreation {

    public static void main(String[] args) {
        System.out.println("=== Kame House Arc 1: Basics & Creation ===\n");

        // 1️⃣ String Creation
        String literal = "Hello";
        char[] chars = {'K', 'r', 'i', 'l', 'l', 'i', 'n'};
        String fromCharArray = new String(chars);
        System.out.println("String literal: " + literal);
        System.out.println("String from char array: " + fromCharArray + "\n");

        // 2️⃣ Basic Methods Demonstration

        // 1. length()
        System.out.println("length of literal: " + literal.length()); // 5

        // 2. charAt()
        System.out.println("charAt(1) of literal: " + literal.charAt(1)); // 'e'

        // 3. isEmpty()
        String empty = "";
        System.out.println("Is empty string empty? " + empty.isEmpty()); // true
        System.out.println("Is literal empty? " + literal.isEmpty() + "\n"); // false

        // 4. toCharArray()
        char[] literalChars = literal.toCharArray();
        System.out.print("Characters in literal: ");
        for(char c : literalChars){
            System.out.print(c + " ");
        }
        System.out.println("\n");

        // 3️⃣ Drill 1: First + Last Character
        System.out.println("=== Drill 1: First + Last Character ===");
        System.out.println("Input: \"hello\" → Output: " + firstLast("hello")); // "ho"
        System.out.println("Input: \"a\" → Output: " + firstLast("a"));         // "aa"
        System.out.println("Input: \"\" → Output: " + firstLast(""));           // ""

        // 4️⃣ Drill 2: Palindrome Check
        System.out.println("\n=== Drill 2: Palindrome Check ===");
        System.out.println("Input: \"madam\" → Output: " + palindromeChecker("madam")); // true
        System.out.println("Input: \"hello\" → Output: " + palindromeChecker("hello")); // false
        System.out.println("Input: \"\" → Output: " + palindromeChecker(""));           // true
    }

    // Drill 1: Return first and last chars as string with edge cases
    static String firstLast(String s) {
        if(s.isEmpty()) return "";
        if(s.length() == 1) return String.valueOf(s.charAt(0)).repeat(2);
        return "" + s.charAt(0) + s.charAt(s.length() - 1);
    }

    // Drill 2: Check if string is palindrome using two-pointer technique
    static boolean palindromeChecker(String s){
        int left = 0, right = s.length() - 1;
        while(left < right){
            if(s.charAt(left) != s.charAt(right)) return false;
            left++; right--;
        }
        return true;
    }
}
