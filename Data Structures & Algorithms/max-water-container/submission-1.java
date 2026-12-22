class Solution {
    public int maxArea(int[] heights) {
       int ltPtr = 0;
       int rtPtr = heights.length-1;

       int dist = rtPtr-ltPtr;

       int vol = dist * Math.min(heights[rtPtr],heights[ltPtr]);

       while(ltPtr<rtPtr){
            if(heights[rtPtr]>heights[ltPtr]){
                ltPtr++;
            }else{
                rtPtr--;
            }

            int currDist = rtPtr-ltPtr;

            int currVol = currDist * Math.min(heights[rtPtr],heights[ltPtr]);

            if(currVol>vol){
                vol=currVol;
            }

       }
       return vol;
    }
}
