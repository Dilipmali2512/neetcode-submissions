class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
         boolean markvisit[] = new boolean[strs.length];
        List<List<String>> ans = new ArrayList<>();

        for (int i = 0; i < strs.length; i++) {
            if (markvisit[i]) {
                continue;
            } else {
                markvisit[i] = true;
            }
            ArrayList<String> temp = new ArrayList<>();
            char s[] = strs[i].toCharArray();
            Arrays.sort(s);
            String sorted = new String(s);
            temp.add(strs[i]);

            for (int j = i + 1; j < strs.length; j++) {
                if (markvisit[j]) {
                    continue;
                }
                char si[] = strs[j].toCharArray();
                Arrays.sort(si);
                String sortedi = new String(si);

                if (sortedi.equals(sorted)) {
                    markvisit[j] = true;
                    temp.add(strs[j]);
                }

            }

            ans.add(temp);
        }

        return ans;
    }
}
