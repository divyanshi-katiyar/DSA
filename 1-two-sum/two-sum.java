class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n=nums.length;
        HashMap<Integer,Integer>f=new HashMap<>();

        for(int i=0;i<n;i++){
            int rem=target-nums[i];
            if(f.containsKey(rem)){
                return new int[]{f.get(rem),i};
            }
            f.put(nums[i],i);
        }
        return new int[]{};
    }
}