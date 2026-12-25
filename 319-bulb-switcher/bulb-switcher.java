class Solution {
    public int bulbSwitch(int n) {
        // only perfect squares have an odd number of divisors so those are the ones which will remain on
        int i = 1;
        int res = 0;
        while (i * i <= n){
            res += 1;
            i++;
        }
        return res;
    }
}