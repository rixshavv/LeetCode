class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        int res[]=new int[2];

        List<Integer> l=new ArrayList<>();
        int i=0;

        for(int ele :nums){
            if(!l.contains(ele)){
                l.add(ele);
            }else{
                res[i++]=ele;
            }
        }

        return res;
    }
}