class Solution {

    public String encode(List<String> strs) {
        if (strs == null || strs.size() == 0)
            return null;
        String joiner = "<-^*--*^->";
        // No special case for [""]!
        // System.out.println("res " + String.join(joiner, strs));
        return String.join(joiner, strs);
    }

    public List<String> decode(String str) {
        // System.out.println("--" + str);
        if (str == null)
            return new ArrayList<String>();
        if (str.length() == 0)
            return Arrays.asList(""); // Special case: encoded "" means [""]

        String joiner = "<-^*--*^->";
        String[] strs = str.split(Pattern.quote(joiner), -1);
        // System.out.println("++" + Arrays.toString(strs));
        return Arrays.asList(strs);
    }
}