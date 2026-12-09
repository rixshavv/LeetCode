class Solution {
    public boolean areOccurrencesEqual(String s) {
        int[] f = new int[26];
        for (char ch : s.toCharArray()) {
            f[ch - 'a']++;
        }
        int freq=0;

        for (int i = 0; i < f.length ; i++) {
            if(f[i] > 0) {
                if(freq == 0) {
                    freq = f[i];
                }
                else if(freq != f[i]) {
                    return false;
                }
            }
        }
        return true;
    }
}