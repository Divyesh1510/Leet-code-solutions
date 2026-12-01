class Solution {
    public String countAndSay(int n) {
        String current = "1";

        for (int step = 1; step < n; step++) {
            StringBuilder next = new StringBuilder();
            int i = 0;

            while (i < current.length()) {
                char digit = current.charAt(i);
                int count = 0;

                while (i < current.length() && current.charAt(i) == digit) {
                    count++;
                    i++;
                }

                next.append(count).append(digit);
            }

            current = next.toString();
        }

        return current;
    }
}