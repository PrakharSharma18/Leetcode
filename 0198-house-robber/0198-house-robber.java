class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        
        int rob=0;
        int skip=0;
        
        for(int i = 0; i<n; i ++){
            int nRob = skip + nums[i]; 
            
            int nSkip;
            
            if (skip > rob) {
                nSkip = skip;
            } else {
                nSkip = rob;
            }
            
            rob = nRob;
            skip = nSkip;
            
            
        }
        if (rob > skip) {
            return rob;
        } else {
            return skip;
        }
    }
}