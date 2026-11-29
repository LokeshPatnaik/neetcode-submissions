class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        HashSet<Integer> hs = new HashSet<>();
        int maxLength = 1;
        for(int n : nums){
            hs.add(n);
        }
        for(int num : nums){
            if(!hs.contains(num-1)){
                int length = 1;
                while(hs.contains(num+length)){
                    length++;
                }
                maxLength = Math.max(maxLength,length);
            }
        }
        return maxLength;
    }
}
