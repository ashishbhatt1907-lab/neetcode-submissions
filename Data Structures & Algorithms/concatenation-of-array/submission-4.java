class Solution {
    public int[] getConcatenation(int[] nums) {
        int v=nums.length;
        int a=v*2;
      
        int[] arr = new int[a];
        for(int i =0;i<nums.length;i++){
            arr[i]=nums[i];
        }
        for(int i=0;i<nums.length;i++){
            arr[i + v] = nums[i];
        }
        return arr;
    }
}