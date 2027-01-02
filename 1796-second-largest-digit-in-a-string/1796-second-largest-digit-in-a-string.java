class Solution {
    public int secondHighest(String s) {
        ArrayList<Integer> list = new ArrayList<>();


        for(char c : s.toCharArray()){
            if(c>='0' && c<='9'){
                list.add(c-'0');
            }
        }

        int max1 = -1, max2 = -1;
        for(int n : list){
            if(n > max1){
                max2 = max1;
                max1 = n;
            }
            else if(n < max1 && n > max2){
                max2 = n;
            }
        }
        return max2;
    }
}