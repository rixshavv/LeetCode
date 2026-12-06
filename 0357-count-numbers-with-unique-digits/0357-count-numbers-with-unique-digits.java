class Solution {
    int res = 1; //0 already included

    public void backtrack(int n, int len, boolean[] used) {
        if (len == n) {
            return;
        }
        for (int i = 0; i <= 9; i++) {
            if (!used[i]) {
                if (len == 0 && i == 0) { //pehla digit kabhi 0 nhi hoga
                    continue;
                }
                used[i] = true;
                res++;
                backtrack(n, len + 1, used);
                used[i] = false;
            }

        }
    }

    public int countNumbersWithUniqueDigits(int n) {
        if (n == 0) {
            return 1;
        }
        boolean[] used = new boolean[10];
        backtrack(n, 0, used);
        return res;
    }
}