class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> hm = new TreeMap<>();

        for(int num:nums){
             hm.merge(num,1,Integer::sum);   

        }


    Map<Integer,List<Integer>> reverseMap = new TreeMap<>(Comparator.reverseOrder());

        for(Map.Entry<Integer,Integer> entry:hm.entrySet()){
            System.out.println(entry.getKey());
            reverseMap.computeIfAbsent(entry.getValue(),key -> new ArrayList<>()).add(entry.getKey());
        } 

        int ans[] = new int[k];

int i=0;
        for(Map.Entry<Integer,List<Integer>> entry:reverseMap.entrySet()){
            for(Integer num:entry.getValue()){
                ans[i]=num;
                i++;
                if(i==k){
                    return ans;
                }
            }
        }
return ans;
    }

    
}
