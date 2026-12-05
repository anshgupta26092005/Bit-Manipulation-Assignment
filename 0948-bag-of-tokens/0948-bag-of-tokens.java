
class Solution {
    public int bagOfTokensScore(int[] tokens, int power) {

        Arrays.sort(tokens);

        int score = 0;
        int maxScore = 0;

        int i = 0, j = tokens.length - 1;

        while (i <= j) {

            if (tokens[i] <= power) {
                power = power - tokens[i++];
                score++;
                maxScore = Math.max(maxScore, score);
            }
            else if (score > 0) {
                power = power + tokens[j--];
                score--;
            }
            else {
                break;
            }
        }

        return maxScore;
    }
}
