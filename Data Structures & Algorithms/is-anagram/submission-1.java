class Solution {
    public boolean isAnagram(String s, String t) {
  int arrayOfChar[] = new int[26];
        for (int i = 0; i < s.length(); i++) {
            arrayOfChar[s.charAt(i)-'a'] += 1;
        }

        for (int i = 0; i < t.length(); i++) {
            arrayOfChar[t.charAt(i)-'a'] -= 1;
        }

        for (int i = 0; i < 26; i++) {
            if (arrayOfChar[i] != 0) {
                return false;
            }
        }

        return true;
    }
}
