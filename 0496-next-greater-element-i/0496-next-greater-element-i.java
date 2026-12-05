class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] result = new int[nums1.length];
        HashMap<Integer , Integer > map = new HashMap<>();
        for (int i = 0 ;i<= nums2.length - 1; i++) {
            if (!map.containsKey(nums2[i])){
                map.put(nums2[i] , i );
            }
        }
        for (int i = 0 ; i <= nums1.length -1 ; i++){
            if (map.get(nums1[i]) == nums2.length - 1){
                result[i] = -1;
            }
            int left = map.get(nums1[i]) ;
            while (left <= nums2.length - 1){
                if ( nums1[i] < nums2[left]){
                    result[i] = nums2[left];
                    break ;
                }
                if (left == nums2.length-1){
                    result [i] = -1;
                }
                left++;
            }
            // if (map.get(nums1[i])+1 <= nums2.length - 1){

            // if (nums1[i] < nums2[map.get(nums1[i])+1]){
            //     result[i] = nums2[map.get(nums1[i])+1] ;
            // }else{
            //     result[i] = -1 ;
            // }
            // }
        }
        return result ; 
       
    }
    // private int greater(int n , int m ){
    //     if (m >= n){
    //         return m ;
    //     }
    //     return -1 ;
    // }
}