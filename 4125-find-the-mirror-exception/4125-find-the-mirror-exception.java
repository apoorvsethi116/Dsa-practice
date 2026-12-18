class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int num : nums){
            set.add(num);
        }

        for(int a : nums){
            if(a == 100){
                if(!set.contains(1)){
                    return 100;
                }
            }
            if(a >= 10 && a<100){
                int x = (a%10)*10 + (a/10);
                if(!set.contains(x)){
                    return a;
                }
            }else if(a<10){
                if(!set.contains(a)){
                    return a;
                }
            }
        }

        return -1;
    }
}