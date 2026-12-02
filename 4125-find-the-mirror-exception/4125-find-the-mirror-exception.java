class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int n = nums.length;
        for( int i = 0 ; i<n ; i++){
            set.add(nums[i]);
        }
        for( int i = 0; i<n ;i++){
            int rev = reverse(nums[i]);
            if( !set.contains(rev)){
                return nums[i];
            }
        }
        return -1;
    }
    public int reverse( int n){
        int sum = 0 ;
        while(n!= 0){
            sum = (sum*10)+ n%10;
            n= n/10;
        }
        return sum ;
    }
}