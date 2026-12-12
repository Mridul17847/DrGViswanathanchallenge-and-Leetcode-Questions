class Solution {
    public long maxProduct(int[] nums) {
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        for(int num : nums){
            int m = Math.abs(num);
            if(m>max1){
                max2 = max1;
                max1 = m;
            }else if(m>max2){
                max2 = m;
            }
        }
        return 100000L*max1*max2;
    }
}