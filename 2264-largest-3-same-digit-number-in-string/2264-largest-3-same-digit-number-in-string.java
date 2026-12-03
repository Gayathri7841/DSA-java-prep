class Solution {
    public String largestGoodInteger(String num) {
        int a = 0, b = 1, c = 2;
        int n = num.length();

        StringBuilder res = new StringBuilder();
        int maxi = -1;

        while (c < n) {
            if (num.charAt(a) == num.charAt(b) &&
                num.charAt(a) == num.charAt(c)) {

                int nu = Integer.parseInt(
                    num.substring(a, c + 1)
                );

                maxi = Math.max(maxi, nu);
            }

            a++;
            b++;
            c++;
        }

        if (maxi == -1) return "";

        if (maxi == 0) return "000";

        return String.format("%03d", maxi);
    }
}