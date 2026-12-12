class Solution {
    public long maxProduct(int[] nums) {
        // int rep = nums[0];
        // long prod = nums[0];
        // for(int i = 1; i<nums.length; i++){
        //     if(nums[i] * prod >= prod){
        //         prod = nums[i] * prod;
        //     }else{
        //        rep = Math.min(Math.abs(nums[i]) , Math.abs(rep));
        //     }


        // }


        // if(prod > 0){
        //     return prod * 100000;
        // }else if(prod < 0){
        //     return prod * -100000;
        // }


        // return 0;
        for(int i = 0; i<nums.length; i++){
            nums[i] = Math.abs(nums[i]);
        }
        
        Arrays.sort(nums);
        int a = nums[nums.length-1];
        int b = nums[nums.length-2];
        // int c = nums.length-3;

        long ans = (long)a * b * 100000;

        return ans;
    }
}