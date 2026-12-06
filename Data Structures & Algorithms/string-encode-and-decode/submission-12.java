class Solution {

    public String encode(List<String> strs) {
        // idea: add ` as string separator
        StringBuilder res = new StringBuilder();

        for (String s: strs) {
            res.append(s);
            res.append('`');
        }
        return new String(res);
    }

    public List<String> decode(String str) {
        List<String> res = new ArrayList<>();
        StringBuilder cur = new StringBuilder();

        for (int i = 0; i < str.length();i++) {
            char curC = str.charAt(i);
            if (curC == '`') {
                res.add(new String(cur));
                cur = new StringBuilder();
            }
            else cur.append(curC);
        }
        return res;
    }
}
