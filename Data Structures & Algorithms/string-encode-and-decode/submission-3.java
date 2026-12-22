class Solution {

    public String encode(List<String> strs) {
            StringBuilder encoded = new StringBuilder();
            for(String str:strs){
             
                
                encoded.append(String.valueOf(str.length()));
                encoded.append("*");
                encoded.append(str);
           

            }

            return encoded.toString();

    }

    public List<String> decode(String str) {
        List<String> ans = new ArrayList<>();
        // System.out.println(str);
        StringBuilder memory = new StringBuilder();
     
        for(int i=0;i<str.length();i++){
            memory.append(str.charAt(i));
            // System.out.println(str.charAt(i));
            
            if(str.charAt(i)=='*'){
                // System.out.println("Star");
                memory.delete(memory.length()-1, memory.length());
               
                int l= Integer.parseInt(memory.toString());
                String prefix = str.substring(i+1,i+1+ l);

                ans.add(prefix);
                // System.out.println(prefix);
                i+=l;
                memory.setLength(0);
            }
        }
        return ans;
    }
}
