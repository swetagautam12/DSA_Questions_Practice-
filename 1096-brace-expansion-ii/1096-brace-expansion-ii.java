class Solution {

    int index = 0;

    public List<String> braceExpansionII(String expression) {

        Set<String> result = parse(expression);

        List<String> ans = new ArrayList<>(result);
        Collections.sort(ans);

        return ans;
    }

    Set<String> parse(String s) {

        Set<String> result = new HashSet<>();
        Set<String> current = new HashSet<>();
        current.add("");

        while (index < s.length() && s.charAt(index) != '}') {

            char ch = s.charAt(index);

            if (ch == ',') {
                result.addAll(current);

                current = new HashSet<>();
                current.add("");

                index++;

            } else {
                Set<String> next = getNext(s);

                Set<String> combined = new HashSet<>();

                for (String a : current) {
                    for (String b : next) {
                        combined.add(a + b);
                    }
                }

                current = combined;
            }
        }

        result.addAll(current);

        return result;
    }

    Set<String> getNext(String s) {

        char ch = s.charAt(index);

        if (Character.isLetter(ch)) {

            Set<String> set = new HashSet<>();
            set.add(String.valueOf(ch));

            index++;

            return set;
        }
        if (ch == '{') {

            index++; // skip "{"

            Set<String> set = parse(s);

            index++; // skip "}"

            return set;
        }

        return new HashSet<>();
    }
}