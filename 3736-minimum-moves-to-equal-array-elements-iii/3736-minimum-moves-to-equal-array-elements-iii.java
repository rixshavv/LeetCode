class Solution {
    public int minMoves(int[] nums) {
        int max=Integer.MIN_VALUE;
        for(int e:nums){
            if(e>max){
                max=e;
            }
        }
        int count=0;
        for(int e:nums){
            count+=Math.abs(max-e);
        }

        return count;
    }
}