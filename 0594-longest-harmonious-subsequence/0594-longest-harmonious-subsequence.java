class Solution {
    public int findLHS(int[] nums) {
        Arrays.sort(nums);
        HashMap<Integer , Integer > map = new HashMap<>();
        for (int i = 0 ; i <= nums.length - 1 ; i++){
            if (map.containsKey(nums[i])){
                map.put(nums[i] , map.get(nums[i] )+ 1 );
            }
            else {
                map.put(nums[i] , 1);
            }
        }
        int max = 0 ;
        for (int key : map.keySet()){
            if (map.containsKey(key + 1)){
                int sum = map.get(key) + map.get(key + 1) ; 
                max = Math.max(max , sum) ;
            }
        }
       return max  ;
    }
}

/*   
[1,2,2,2,3,3,5,7]
{1 = 1 , 2 = 3 , 3 = 2 , 5 = 1 , 7 = 1 }


*/