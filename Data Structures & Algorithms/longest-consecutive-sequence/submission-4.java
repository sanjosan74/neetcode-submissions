class Solution {
    public int longestConsecutive(int[] nums) {
        Arrays.sort(nums);
        // Arrays.stream(nums).forEach(System.out::println);
        
        int headIndex = 0;
        int endIndex = 1;
        int difference=-1;
        int ans=1;
        int prevAns=1;
        if(nums.length==0){
            return 0;
        }
        for(int i=1;i<nums.length;i++){
            difference=nums[i]-nums[i-1];
            // System.out.println("nums[" + "] "+ headIndex + "-  "+endIndex);
            // System.out.println(nums[endIndex]+" - "+nums[endIndex-1] );
            // System.out.println("diff : "+difference);
            if(difference==1){
                ans++;
            }else if(difference==0){
                headIndex=i;
                }
                else{
                headIndex=i;

                if(prevAns<ans){
                    prevAns=ans;
                }
                
                ans=1;
            }
            endIndex++;
        }

        if(prevAns<ans){
                    prevAns=ans;
                }

        return prevAns;
    }
}
