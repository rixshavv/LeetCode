class Solution {
    PriorityQueue<Integer> pq=new PriorityQueue<>();

    public void digitsum(int ele){
        int sum=0;
        while(ele!=0){
            int d=ele%10;
            sum+=d;
            ele/=10;
        }
        pq.offer(sum);
    }
    public int minElement(int[] nums) {

        for(int ele:nums){
            digitsum(ele);
        }

        return pq.peek();
    }
}