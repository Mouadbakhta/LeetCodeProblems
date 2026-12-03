class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        if (ransomNote.length() > magazine.length()) {
            return false;
        }
        HashMap<Character, Integer> map1 = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();
        for (char c : magazine.toCharArray()) {
            if (map2.containsKey(c)) {
                map2.put(c, map2.get(c) + 1);
            } else {
                map2.put(c, 1);
            }
        }
        for (char c : ransomNote.toCharArray()) {
            if (map1.containsKey(c)) {
                map1.put(c, map1.get(c) + 1);
            } else {
                map1.put(c, 1);
            }
        }
        boolean weCan = false ;
        for (Map.Entry<Character , Integer> entry : map1.entrySet()){
            if (map2.containsKey(entry.getKey())){                                        
                if (map2.get(entry.getKey()) >= entry.getValue()){
                    weCan = true ; 
                }else {
                   return false ;
                }
                
            }else {
               return false ; 
            }
        }
        if (weCan){
            return true ;
        }else {

        return false ; 
        }
    }
}