class Solution {
    int res=0;
    public void backtrack(boolean [] used , int pos, int n){
        if(pos>n){
            res++;
            return;
        }
        for(int num=1;num<=n;num++){
            if(!used[num] && ((num%pos==0 ) || (pos%num==0))){
                used[num]=true;
                backtrack(used,pos+1,n);
                used[num]=false;
            }
        }
    }
    public int countArrangement(int n) {
        boolean used[]=new boolean[n+1];
        backtrack(used,1,n);
        return res;
    }
}