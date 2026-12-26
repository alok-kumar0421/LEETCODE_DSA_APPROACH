// class Solution {
//     public void solve(int idx, int [] nums, ArrayList<Integer> result, ArrayList<Integer> temp, int prev){

//         if(idx>=nums.length){
//             if(temp.size()>result.size()){
//                 result.clear();
//                 result.addAll(temp);
//             }
//             return;
//         }

//         if(prev==-1 || (nums[idx]%prev==0)){
//             temp.add(nums[idx]);
//             solve(idx+1, nums, result, temp, nums[idx]);
//             temp.remove(temp.size()-1);
//         }

//         solve(idx+1, nums, result, temp, prev);
//     }
//     public List<Integer> largestDivisibleSubset(int[] nums) {
//         Arrays.sort(nums);
//         ArrayList<Integer> temp = new ArrayList<>();
//         ArrayList<Integer> result = new ArrayList<>();
//         solve(0, nums, result , temp, -1);
//         return result;
//     }
// }

public class Solution {

    public List<Integer> largestDivisibleSubset(int[] nums) {
        Arrays.sort(nums);

        int n = nums.length;
        int[] t = new int[n];
        Arrays.fill(t, 1);

        int[] prevIdx = new int[n];
        Arrays.fill(prevIdx, -1);

        int lastChosenIndex = 0;
        int maxL = 1;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[i] % nums[j] == 0) {
                    if (t[i] < t[j] + 1) {
                        t[i] = t[j] + 1;
                        prevIdx[i] = j;
                    }

                    if (t[i] > maxL) {
                        maxL = t[i];
                        lastChosenIndex = i;
                    }
                }
            }
        }

        List<Integer> result = new ArrayList<>();
        while (lastChosenIndex >= 0) {
            result.add(nums[lastChosenIndex]);
            lastChosenIndex = prevIdx[lastChosenIndex];
        }

        return result;
    }
}