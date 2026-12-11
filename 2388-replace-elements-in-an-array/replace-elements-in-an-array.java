class Solution {
    public int[] arrayChange(int[] nums, int[][] op) {
        HashMap<Integer,Integer> map = new HashMap<>();
        HashMap<Integer,Integer> rev_map = new HashMap<>();

        int n = nums.length;
        for(int i=0;i<n;i++){
            map.put(i,nums[i]);
            rev_map.put(nums[i],i);
        }
        int m =op.length;
        for(int i=0;i<m;i++){
            int a = op[i][0];
            int b = op[i][1];

           
                int idx = rev_map.get(a);
                map.put(idx,b);
                rev_map.remove(a);
                rev_map.put(b,idx);
            
        }
       for(int i=0;i<n;i++){
        nums[i]=map.get(i);
       }
        return nums;
    }
}