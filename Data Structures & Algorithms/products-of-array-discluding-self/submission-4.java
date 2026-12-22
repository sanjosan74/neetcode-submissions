class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] pre = new int[nums.length];
        int[] suf = new int[nums.length];
        int n=nums.length;
        int i=1;
        
        pre[0]=1;
        for(int j=0;j<nums.length-1;j++){
            
            pre[i]=pre[i-1]*nums[j];
            System.out.println(pre[i]);
            i++;
        }
        // suf[]
        suf[n-1]=1;
        int k=n-2;
        for(int j=n-1;j>0;j--){
            
            suf[k]=suf[k+1]*nums[j];
            System.out.println(suf[k]);
            k--;
        }

        for(int j=0;j<nums.length;j++){
            nums[j]=pre[j]*suf[j];
        }
        return nums;
    }
}  
