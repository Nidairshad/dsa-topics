

/* level : hard
* You are given an array of names of students.
You need to sort them alphabetically, but with a twist:

After sorting, the names that start with a
* vowel should come first, in alphabetical order,
* followed by the rest of the names, also in alphabetical order.

Input Example:
String[] students = {"zainab", "ahmed", "umar", "george","ibrahim"}
* Output :
* {"ahmed","ibrahim","umar",george , zainab}
*/
package Sortingss.selectionSortpracticequestions;

public class Problem1 {

    public static void main(String[] args) {
        String[] students = {"zainab", "ahmed", "umar", "george", "ibrahim"};

        selectionSortAlphabetically(students);

        // Print sorted array
        for (String s : students) {
            System.out.print(s + " ");
        }
    }

    static void selectionSortAlphabetically(String[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int smallest = i;

            for (int j = i + 1; j < n; j++) {
                if (compare(arr[j], arr[smallest]) < 0) {
                    smallest = j;
                }
            }

            // Swap arr[i] and arr[smallest]
            String temp = arr[i];
            arr[i] = arr[smallest];
            arr[smallest] = temp;
        }
    }

    // Make static so we can call from static compare()
    static boolean isVowelChar(String element) {
        char ch = Character.toLowerCase(element.charAt(0));
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u';
    }

    // Compare function for Selection Sort
    static int compare(String a, String b) {
        boolean aVowel = isVowelChar(a);
        boolean bVowel = isVowelChar(b);

        if (aVowel && bVowel) {
            return a.compareTo(b); // alphabetical
        } else if (aVowel) {
            return -1; // a comes first
        } else if (bVowel) {
            return 1;  // b comes first
        } else {
            return a.compareTo(b); // both consonants, alphabetical
        }
    }
}
