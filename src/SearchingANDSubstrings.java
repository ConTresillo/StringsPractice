// SearchingANDSubstrings.java
// Training Arc 2: Searching & Substrings — Master Roshi’s Java Manual for Krillin

public class SearchingANDSubstrings {

    public static void main(String[] args) {
        System.out.println("=== Kame House Arc 2: Searching & Substrings ===\n");

        // Demo key methods on example string
        String sample = "krillin";

        System.out.println("Sample String: " + sample);
        System.out.println("indexOf('i'): " + sample.indexOf('i'));          // 2
        System.out.println("lastIndexOf('i'): " + sample.lastIndexOf('i'));  // 5
        System.out.println("contains(\"ill\"): " + sample.contains("ill"));  // true
        System.out.println("substring(2,5): " + sample.substring(2, 5));     // "ril"

        // Challenge 3 drill tests
        System.out.println("\n=== Challenge 3: middleSegment Method ===");
        System.out.println("middleSegment(\"xxa123byy\") = " + middleSegment("xxa123byy"));
        System.out.println("middleSegment(\"aaab\") = " + middleSegment("aaab"));
        System.out.println("middleSegment(\"xyz\") = " + middleSegment("xyz"));

        // Mini drills test
        System.out.println("\n=== Mini Drills ===");
        System.out.println("containsKi(\"KameHouse\") = " + containsKi("KameHouse"));     // false
        System.out.println("containsKi(\"KrilinKi\") = " + containsKi("KrilinKi"));       // true
        System.out.println("extractDragon(\"GokuDragonBall\") = " + extractDragon("GokuDragonBall"));
        System.out.println("extractDragon(\"NoDragonHere\") = " + extractDragon("NoDragonHere"));
        System.out.println("firstLastVowel(\"krillin\") = " + firstLastVowel("krillin"));
        System.out.println("firstLastVowel(\"sky\") = " + firstLastVowel("sky"));
    }

    /*
    // ===========================
    // Key Methods Summary - Arc 2
    // ===========================


      5. indexOf(char/substring)
        - Finds the first occurrence index of the char or substring.
        - Returns -1 if not present.
      Example: "krillin".indexOf('i') → 2



      6. lastIndexOf(char/substring)
        - Finds the last occurrence index of the char or substring.
        - Returns -1 if not present.
        Example: "krillin".lastIndexOf('i') → 5



      7. contains(String)
        - Checks if a substring is present in the string.
        - Returns boolean.
      Example: "krillin".contains("ill") → true



      8. substring(startIndex) or substring(startIndex, endIndex)
        - Extracts part of the string from startIndex (inclusive) to endIndex (exclusive).
        - If only startIndex given, returns substring till end.
      Example: "krillin".substring(2,5) → "ril"

      9. matches(regex)


     */

    // ===========================
    // Challenges & Mini drills
    // ===========================

    // Challenge 3: Return substring from first 'a' to last 'b' inclusive, else "Not found"
    static String middleSegment(String s) {
        int a = s.indexOf('a');
        int b = s.lastIndexOf('b');
        if(a != -1 && b != -1 && a <= b){
            return s.substring(a, b + 1);
        }
        return "Not found";
    }

    // Mini Drill 1: Case-sensitive check if string contains "ki"
    static boolean containsKi(String s){
        return s.contains("ki");
    }

    // Mini Drill 2: Extract substring "Dragon" from input if present
    static String extractDragon(String s) {
        int start = s.indexOf("Dragon");
        if(start == -1) return "NOPE!";
        return s.substring(start, start + "Dragon".length());
    }

    // Mini Drill 3: Return first and last vowels found concatenated, else "NOPE!"
    static String firstLastVowel(String s){
        String vowels = "aeiou";
        char first = 0, last = 0;
        int n = s.length();

        for(int i = 0; i < n; i++){
            char c = Character.toLowerCase(s.charAt(i));
            if(vowels.indexOf(c) != -1){
                first = s.charAt(i);
                break;
            }
        }
        for(int i = n - 1; i >= 0; i--){
            char c = Character.toLowerCase(s.charAt(i));
            if(vowels.indexOf(c) != -1){
                last = s.charAt(i);
                break;
            }
        }
        if(first == 0 || last == 0) return "NOPE!";
        return "" + first + last;
    }
}
