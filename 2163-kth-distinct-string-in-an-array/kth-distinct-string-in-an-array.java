class Solution {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashMap<String,Integer> map = new LinkedHashMap<>();
        for(String str : arr){
            if(map.containsKey(str)){
                map.put(str,map.get(str)+1);
            }else{
                map.put(str,1);
            }
        }
        ArrayList<String> list = new ArrayList<>();
        for(String str : map.keySet()){
            if(map.get(str)==1){
                list.add(str);
            }
        }

        if(k<=list.size()){
            return list.get(k-1);
        }
        return "";
    }
}