class Solution {
    public int maximumCount(int[] arr) {
        int countp = 0, countn = 0;
        for(int n : arr){
            if(n > 0) countp++;
            if(n < 0) countn++;
        }
        if(countp > countn) return countp;
        return countn;
    }
}