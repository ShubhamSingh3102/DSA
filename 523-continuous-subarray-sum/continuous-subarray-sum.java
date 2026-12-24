class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        // remainder, Index

        int n = nums.length;
        int[] prefix = new int[n];
        prefix[0] = nums[0];
        map.put(0, -1);

        for(int i = 1; i < n; i++){
            prefix[i] = prefix[i-1] + nums[i];
        }

        for(int i = 0; i < prefix.length; i++){
            int rem = prefix[i] % k;
            
            if(map.containsKey(rem)){
                if(i - map.get(rem) >= 2){
                    return true;
                }
            }else{
                map.put(rem, i);
            }
        }
        return false;        
    }
}