
class Solution {
    public String reversePrefix(String word, char ch) {
        int i = 0;

        while (i < word.length() && word.charAt(i) != ch) {
            i++;
        }

        if (i == word.length()) {
            return word;
        }

        String ans = "";

        for (int j = i; j >= 0; j--) {
            ans += word.charAt(j);
        }

        for (int j = i + 1; j < word.length(); j++) {
            ans += word.charAt(j);
        }

        return ans;
    }
}
