import java.util.Scanner;

public class fifteen {

    public static void anagramchecker() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String str1 = sc.nextLine().replaceAll("\\s", "").toLowerCase();

        System.out.print("Enter second string: ");
        String str2 = sc.nextLine().replaceAll("\\s", "").toLowerCase();

        if (str1.length() != str2.length()) {
            System.out.println("Strings are NOT anagrams!");
            sc.close();
            return;
        }

        int[] count = new int[26]; // for 26 letters

        // Count letters in first string
        for (int i = 0; i < str1.length(); i++) {
            count[str1.charAt(i) - 'a']++;
        }

        // Subtract letters from second string
        for (int i = 0; i < str2.length(); i++) {
            count[str2.charAt(i) - 'a']--;
        }

        // Check if all counts are zero
        boolean isAnagram = true;
        for (int i = 0; i < 26; i++) {
            if (count[i] != 0) {
                isAnagram = false;
                break;
            }
        }

        if (isAnagram) {
            System.out.println("Strings are anagrams!");
        } else {
            System.out.println("Strings are NOT anagrams!");
        }

        sc.close();
    }

    public static void main(String[] args) {
        anagramchecker();
    }
}