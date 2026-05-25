class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer>map=new HashMap<>();
        int ans[]=new int[2];
        for(int i=0;i<nums.length;i++){
            int c=target-nums[i];
            if(map.containsKey(c)){
                ans[0]=map.get(c);
                ans[1]=i;
                break;
            }
            else{
                map.put(nums[i],i);
            }
            
           
        }
        return ans;
        
    }
}