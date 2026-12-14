
class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder(s);
        int i = 0;
        while (i < sb.length() - 1) {
            int x = sb.charAt(i);
            int y = sb.charAt(i + 1);
            if (Math.abs(x - y) == 1 ||
                Math.abs(x - y) == 25) {
                sb.delete(i, i + 2);
                if (i > 0) {
                    i--;
                }
            } else {
                i++;
            }
        }
        return sb.toString();
    }
}
