class Solution {
    public String intToRoman(int num) {
        HashMap<Integer ,String> map  = new HashMap<>();
        map.put(1, "I");
        map.put(5, "V");
        map.put(10, "X");
        map.put(50, "L");
        map.put(100, "C");
        map.put(500, "D");
        map.put(1000, "M");
        String result = "";
        int[] values = {1000 , 500 , 100 , 50 , 10,5,1};
        for (int val : values){
            int count = num / val ;

            if(count > 0){
                result +=map.get(val).repeat(count);
                num %= val;
            }
        }
        result = result.replace("DCCCC" , "CM")
                       .replace("LXXXX" , "XC")
                       .replace("CCCC" , "CD")
                       .replace("XXXX", "XL")
                       .replace("VIIII" , "IX")
                       .replace("IIII","IV");

        return result ; 




        // if (num % 1000 != 0 ){
        //     result += (num%1000)* map.get(1000);
        //     num -= (num%1000)*1000 ;
        // }
        // if (num % 500 != 0){
        //     result += (num % 500) * map.get(500);
        // }
        // if (num % 100 != 0){
        //     result += (num % 100) * map.get(100);
        //     num -= (num % 100) * 100 ;
        // }
        // if (num % 50 != 0){
        //     result += (num % 50) * map.get(50);
        // }
        // if (num % 10 != 0){
        //     result += (num % 10) * map.get(10);
        //     num -= (num % 10) * 10 ;
        // }
        // if (num % 5 != 0){
        //     result += (num % 5) * map.get(5);
        // }
        // if (num % 1 != 0){
        //     result += (num % 1) * map.get(1);
        // }
    }
}