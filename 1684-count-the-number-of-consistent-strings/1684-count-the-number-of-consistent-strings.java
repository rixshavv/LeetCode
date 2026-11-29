class Solution {
    List<Character> l;
    public int countConsistentStrings(String allowed, String[] words) {
        l=new ArrayList<>();
        for(char ch:allowed.toCharArray()){
            l.add(ch);
        }
        int count=0;

        for(String word:words){
            if(isAllowed(word)){
                count++;
            }
        }

        return count;
    }
    public boolean isAllowed(String word){
        for(char ch:word.toCharArray()){
            if(!l.contains(ch)){
                return false;
            }
        }
        return true;
    }
}