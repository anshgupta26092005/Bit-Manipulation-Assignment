class Solution {
    public boolean hasAlternatingBits(int n) {
        while (n > 1) {
            int result = n << 1;
            result = n ^ result;

            if ((result & 2) == 0) {
                return false;
            }

            n = n >> 1;
        }

        return true;
    }
}