class Solution {
    public int lengthOfLastWord(String s) {
        int count = 0;
        int i = s.length()-1;
        while(i>=0 && s.charAt(i) == ' ')
            i--;
        
        while(i>=0 && s.charAt(i) != ' ') {
            char ch = s.charAt(i);
            
            if((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z'))
                count++;
            i--;
        }

        return count;
    }
}