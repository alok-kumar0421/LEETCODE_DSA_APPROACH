class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int i = 0;
        int j = 0;
        int size=0;
        ArrayList<Character> list = new ArrayList<>();
        while(j<n){
            if(list.contains(s.charAt(i))){
                while(list.contains(s.charAt(j))){
                    list.remove(0);
                    i++;
                }
            }
            list.add(s.charAt(j));
            size = Math.max(size,j-i+1);
            j++;
        }
        return size;
    }
}