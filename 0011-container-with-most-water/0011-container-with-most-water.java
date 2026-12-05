class Solution {
    public int maxArea(int[] height) {
        int lb = 0;
        int rb = height.length-1;
        int max = 0;
        while(lb<rb){
            int area = Math.min(height[lb],height[rb])*(rb-lb);
            max = Math.max(max,area);
            if(height[lb]<height[rb]){
                lb++;
            }else{
                rb--;
            }
        }
        return max;
    }
}