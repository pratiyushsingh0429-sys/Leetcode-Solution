class Solution {
    public int trailingZeroes(int n) {
     int i =5;
     int res =0;
     while(n>=i) {
        res = res +n/i;
        i = i*5;
     }
     return res;
    }
}