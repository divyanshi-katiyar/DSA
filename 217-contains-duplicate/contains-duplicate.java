class Solution {
    public boolean containsDuplicate(int[] nums) {
        int n=nums.length;
        HashSet<Integer> s= new HashSet<>();

        for(int num:nums){
            if(s.contains(num)){
                return true;
            }
            s.add(num);
        }
        return false;
    }
}