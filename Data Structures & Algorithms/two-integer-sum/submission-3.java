class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> prevInt=new HashMap<>();
        for (int i =0;i<nums.length;i++){
            int num=nums[i];// this stores the nums value 
            int diff= target - num; // we check for difference of how many numbers we need 
            if(prevInt.containsKey(diff)){
                // if the difference contain in the map return the index of the prev and the current int 
                return new int[] {prevInt.get(diff),i};
            }
            prevInt.put(num,i);// if not contian than we store it to look for later 

        }
        return new int[] {};
    }
}
