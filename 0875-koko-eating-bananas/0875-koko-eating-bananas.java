class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low =1;
        int high =0;
        for(int pile:piles){
            high =Math.max(pile,high);
        }
        int answer = high;
        while(low<=high){
            int speed = low+(high-low)/2;
            long requiredhours = calculatehour(piles,speed);
            if(requiredhours<=h){
                answer= speed;
                high = speed-1;
            }else{
                low = speed+1;
            }
        }
        return answer;
    }
    private long calculatehour(int[] piles, int speed){
        long hours = 0;
        for(int pile:piles){
            hours += (pile+speed-1)/speed;
        }
          return hours;
    }
}