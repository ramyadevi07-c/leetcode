import java.util.*;

class Solution {
    public List<String> commonChars(String[] words) {
        int[] minFreq = new int[26];
        Arrays.fill(minFreq, Integer.MAX_VALUE);

        for (String word : words) {
            int[] freq = new int[26];
            for (int i = 0; i < word.length(); i++) {
                freq[word.charAt(i) - 'a']++;
            }
            for (int c = 0; c < 26; c++) {
                minFreq[c] = Math.min(minFreq[c], freq[c]);
            }
        }

        List<String> result = new ArrayList<>();
        for (int c = 0; c < 26; c++) {
            String ch = String.valueOf((char) ('a' + c));
            for (int count = 0; count < minFreq[c]; count++) {
                result.add(ch);
            }
        }
        return result;
    }
}