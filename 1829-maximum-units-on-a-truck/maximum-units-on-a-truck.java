class Solution {
    public int maximumUnits(int[][] ba, int t) {
        int sum=0;
        Arrays.sort(ba,(a,b)->b[1]-a[1]);

        for(int i=0;i<ba.length;i++){
            int a = ba[i][0];
            int b = ba[i][1];

            if(t>=a){
                sum+=a*b;
                t=t-a;
            }else{
                sum+=t*b;
                break;
            }
        }
        return sum;
    }
}