class Solution {
    // public int longestConsecutive(int[] nums) {
    //     Arrays.sort(nums);
        
    //     int headIndex = 0;
    //     int endIndex = 1;
    //     int difference=-1;
    //     int ans=1;
    //     int prevAns=1;
    //     if(nums.length==0){
    //         return 0;
    //     }
    //     for(int i=1;i<nums.length;i++){
    //         difference=nums[i]-nums[i-1];
    //         // System.out.println("nums[" + "] "+ headIndex + "-  "+endIndex);
    //         // System.out.println(nums[endIndex]+" - "+nums[endIndex-1] );
    //         // System.out.println("diff : "+difference);
    //         if(difference==1){
    //             ans++;
    //         }else if(difference==0){
    //             headIndex=i;
    //             }
    //             else{
    //             headIndex=i;

    //             if(prevAns<ans){
    //                 prevAns=ans;
    //             }
                
    //             ans=1;
    //         }
    //         endIndex++;
    //     }

    //     if(prevAns<ans){
    //                 prevAns=ans;
    //             }

    //     return prevAns;
    // }


    public int longestConsecutive(int[] nums) {

        if(nums.length==0){
            return 0;
        }
        int prevAns=1;
        int ans=1;
        Set<Integer> set = new HashSet<>();
    for (int num : nums) {
        set.add(num);
    }

    Set<Integer> heads =  new HashSet<>();

    for (int num : nums) {
        if(!set.contains(num-1)){
            heads.add(num);
        }
    }

    for(int head : heads){
        // System.out.println(head);
        for(int n:nums){
if(set.contains(head+1)){
            ans++;
            head=head+1;
        }else{
            if(prevAns<ans){
                prevAns=ans;
            }
            ans=1;
        }
        }
        


    }
        return prevAns;
    }
}
