class Solution {
    public int mostWordsFound(String[] arr) {
        /*int max = 0;
        for(String n : arr){
            int lenOfEachWord = n.split(" ").length;
            if(lenOfEachWord > max) max = lenOfEachWord;
        }
        return max;*/

        /*int max = 0;
        for(String n : arr){
            int count = 0;
            String s = n;
            int left = 0;
            while(left < s.length()){
                if(s.charAt(left) == ' ' ) count++;
                left++;
            }
            if(count+1 > max) max = count+1;
        }
        return max;*/


        int max = 0;
        for(String n : arr){
            int count = 0;
            String s = n;
            int left = 0;
            while(left < s.length()){
                char ch = s.charAt(left);
                if(ch == ' ') count++;
                left++;
            }
            if(count+1 > max) max = count+1;
        }
        return max;
    }
}