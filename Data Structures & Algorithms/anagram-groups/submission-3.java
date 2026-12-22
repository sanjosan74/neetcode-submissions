// class Solution {
//     public List<List<String>> groupAnagrams(String[] strs) {

//         Map<String,HashMap> signatureList = new HashMap<>();

//         for(String str:strs){
            
//             HashMap<Character, Integer> sign = new HashMap<>(); 
//             for (int i = 0; i < str.length(); i++) {
//                 char c = str.charAt(i);
//                 sign.merge(c,1,Integer::sum);
//             }
//             signatureList.put(str,sign);

//         }

//         List<List<String>> ans= new ArrayList<>();
//         Map<HashMap,List<String>> ansMap= new HashMap<>();

//         for (Map.Entry<String, HashMap> entry : signatureList.entrySet()) {
//             String key = entry.getKey();
//             // System.out.println(key);
            
//     ansMap.computeIfAbsent(entry.getValue(), k -> new ArrayList<>())
//       .add(entry.getKey());
            
//             // int count = entry.getValue();
//         }

//         for (Map.Entry<HashMap,List<String>> entry:ansMap.entrySet()){
//             ans.add(entry.getValue());
//         }
        
//         return ans;
//     }
// }
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<Map<Character, Integer>, List<String>> ansMap = new HashMap<>();

        for (String str : strs) {
            Map<Character, Integer> sign = new HashMap<>();
            for (int i = 0; i < str.length(); i++) {
                sign.merge(str.charAt(i), 1, Integer::sum);
            }
            ansMap.computeIfAbsent(sign, k -> new ArrayList<>()).add(str);
        }

        return new ArrayList<>(ansMap.values());
    }
}