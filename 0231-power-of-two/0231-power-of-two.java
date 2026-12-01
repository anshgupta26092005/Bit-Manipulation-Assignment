import java.util.Scanner;
class Solution {
    public boolean isPowerOfTwo(int n) {
         
        boolean result =  n > 0 && (n & (n - 1)) == 0;
        return result;
    }
}