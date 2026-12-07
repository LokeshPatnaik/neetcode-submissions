class Solution {
    public int minEatingSpeed(int[] piles, int h) {
      int low = 1;
      int high = Integer.MIN_VALUE;
      for(int p : piles){
        if(p>high){
            high = p;
        }
      }
       int result = high;
      while(low<=high){
        int mid = low + (high - low)/2;
        long totalTime = 0;
        for(int num : piles){
            totalTime += (int)Math.ceil((double)num/mid);
        }
        if(totalTime<=h){
            result = mid;
            high = mid-1;
        }else{
            low = mid+1;
        }
      }
      return result;
    }
}
