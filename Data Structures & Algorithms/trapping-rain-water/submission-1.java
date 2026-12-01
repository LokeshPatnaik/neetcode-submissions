class Solution {
    public int trap(int[] height) {
        if(height.length<=2){
            return 0;
        }
        int leftWall = height[0];
        int totalWater = 0;
        int tempWater = 0;
        int peak = 0;
        for(int i=1;i<height.length;i++){
            if(height[i]>=leftWall){
               peak = i;
               totalWater += tempWater;
               tempWater = 0;
               leftWall = height[i];   
            }else{
              tempWater += leftWall - height[i];
            }
        }
        int rightWall = height[height.length-1];
        for(int i=height.length-2;i>peak;i--){
            if(height[i]>=rightWall){
               rightWall = height[i];
            }else{
                totalWater += (rightWall-height[i]);
            }
        }
        return totalWater;
    }
}
