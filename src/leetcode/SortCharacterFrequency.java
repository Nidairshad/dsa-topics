package leetcode;
// problem 451
public class SortCharacterFrequency {

    public String frequencyCount(String s) {
        if (s == null || s.length() == 0) return "";

        // Step 1: Count frequency
        int[] freq = new int[256];
        for (char c : s.toCharArray()) {
            freq[c]++;
        }

        // Step 2: Create buckets (max frequency = s.length)
        StringBuilder[] buckets = new StringBuilder[s.length() + 1];
        for (int i = 0; i < buckets.length; i++) {
            buckets[i] = new StringBuilder();
        }

        // Put characters in the correct bucket
        for (int i = 0; i < 256; i++) {
            if (freq[i] > 0) {
                buckets[freq[i]].append((char) i);
            }
        }

        // Step 3: Build answer from highest freq → lowest
        StringBuilder result = new StringBuilder();
        for (int f = s.length(); f >= 1; f--) {
            for (char c : buckets[f].toString().toCharArray()) {
                result.append(String.valueOf(c).repeat(f));
            }
        }

        return result.toString();
    }

    public static void main(String args[]) {
        SortCharacterFrequency obj = new SortCharacterFrequency();
        System.out.println(obj.frequencyCount("tree"));   // eert or eetr
        System.out.println(obj.frequencyCount("cccaaa")); // cccaaa or aaaccc
    }
}
