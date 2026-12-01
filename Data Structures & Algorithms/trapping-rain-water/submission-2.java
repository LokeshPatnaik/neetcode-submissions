class Solution {
    public int trap(int[] height) {
        if(height.length<=2){
            return 0;
       }
        int l = 0;
        int r = height.length-1;
        int lMax = 0;
        int rMax = 0;
        int tWater = 0;
        while(l<r){
            lMax = Math.max(lMax,height[l]);
            rMax = Math.max(rMax,height[r]);
            if(lMax<rMax){
                tWater += (lMax-height[l]);
                l++;
            }else{
                tWater += (rMax-height[r]);
                r--;
            }
        }
        return tWater;
    }
}
