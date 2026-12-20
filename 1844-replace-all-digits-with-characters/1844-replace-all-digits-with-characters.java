class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s);
        for (int i = 1 ; i <= s.length() - 1 ; i++){
            if (Character.isDigit(s.charAt(i)) ){
                sb.setCharAt(i,shift(s.charAt(i-1),s.charAt(i) - '0'));
            }
        }
        return  sb.toString() ;
    }
    private Character shift(Character c , int n){
        return (char) (c+n);
    }
}