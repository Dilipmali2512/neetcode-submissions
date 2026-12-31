class Solution {

      public static String encode(List<String> strs) {
        String ans = "";
        for (int i = 0; i < strs.size(); i++) {
            String cus = strs.get(i);
            if (cus == "") {
                ans = ans + "#" + 0 + "#";
                continue;
            }
            if (cus.charAt(0) == '#') {
                ans = ans + (cus.length() - 1) + "#" + cus.substring(1);
            } else {
                ans = ans + "#" + (cus.length()) + "#" + cus;
            }
        }
        System.out.println("this is ans " + ans);
        decode(ans);
        return ans;
    }

    public static List<String> decode(String str) {
        List<String> ans = new ArrayList<>();
        for (int i = 0; i < str.length(); i++) {
            System.out.println("this is i" + i);
            if (str.charAt(i) == '#') {
                String subS = str.substring(i + 1);
                int subSHI = subS.indexOf("#");
                System.out.println("subSHI" + subSHI);
                String ls = subS.substring(0, subSHI);
                int l = Integer.parseInt(ls);
                System.out.println("l " + l);

                if (l == -1) {
                    ans.add("");
                    i = i + 2;
                    continue;
                }
                ans.add(subS.substring(subSHI + 1, subSHI + 1 + l));
                System.out.println(subS.substring(subSHI + 1, subSHI + 1 + l));
                i = i + subSHI + 1 + l;
            } else {
                String subS = str.substring(i);
                int subSHI = subS.indexOf("#");
                System.out.println("subSHI" + subSHI);
                String ls = subS.substring(0, subSHI);
                int l = Integer.parseInt(ls);
                ans.add("#" + subS.substring(subSHI + 1, Math.min(subSHI + 1 + l, subS.length())));
                System.out.println("#" + subS.substring(subSHI + 1, Math.min(subSHI + 1 + l, subS.length())));
                i = i + subSHI + l;
            }
        }

        System.out.println("This is decode");
        for (int i = 0; i < ans.size(); i++) {
            System.out.println(ans.get(i));
        }

        return ans;
    }
}
