class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        for (int[] row : image){
            int left = 0;
            int rigth = row.length -1 ;
            while(left <= rigth){
                int temp = row[left]^1;
                row[left] = row[rigth] ^ 1;
                row[rigth] = temp ;
                left ++;
                rigth -- ;
            }
        }
        return image ;
        
    }
}