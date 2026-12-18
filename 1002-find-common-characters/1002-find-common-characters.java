class Solution {
    public List<String> commonChars(String[] words) {
        List<String> res = new ArrayList<>();
        for (char c : words[0].toCharArray()) {
            String ch = String.valueOf(c);
            boolean inall = true;
            for (int i = 1; i < words.length; i++) {
                if (words[i].contains(ch)) {
                   words[i] = words[i].replaceFirst(ch, "");
                } else {
                    inall = false;
                    break;
                }
            }
            if (inall) {
                res.add(ch);
            }
        }
        return res;
    }
}