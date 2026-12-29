class Solution {
    int n;
    public boolean solve(String s, int i, int j){
        if(i>j){
            return true;
        }
        if(s.charAt(i)==s.charAt(j)){
            return solve(s,i+1,j-1);
        }
        return false;
    }
    public int countSubstrings(String s) {
        n = s.length();
        int count=0;
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                if(solve(s,i,j)){
                    count++;
                }
            }
        }
        return count;
    }
}