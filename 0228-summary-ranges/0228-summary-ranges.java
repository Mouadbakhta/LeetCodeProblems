class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> result = new ArrayList<>();
        if (nums.length == 0){
            return result ;
        }
        int slow = nums[0] ;
        for (int i = 1 ; i < nums.length ; i++){
            if (nums[i] != nums[i - 1] + 1 ){
                if (slow == nums[i-1]){
                    result.add(String.valueOf(slow));
                }else {
                    result.add(slow + "->" + nums[i-1]);
                }
            slow = nums[i];
            }
        }
        if (slow == nums[nums.length - 1]){
            result.add(String.valueOf(slow));
        }else {
            result.add(slow + "->" + nums[nums.length-1]);
        }

        return result ;
    }
}