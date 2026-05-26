class Solution {
    public int missingNumber(int[] nums) {
        HashSet<Integer>set=new HashSet<>();
        
        int last=nums.length;
        for(int i=0;i<last;i++){
                set.add(nums[i]);
        }
        for(int i=0;i<nums.length;i++){
            if(!set.contains(i)) return i;
        }
        return last;

    }
}