class Solution {
    public boolean isAnagram(String s, String t) {
    
        if (s.length() != t.length()) return false; // quick check

        HashMap<Character, Integer> ss = new HashMap<>();
        HashMap<Character, Integer> t_map = new HashMap<>();

        // Count chars in s
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            ss.put(c, ss.getOrDefault(c, 0) + 1);
        }

        // Count chars in t
        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            t_map.put(c, t_map.getOrDefault(c, 0) + 1);
        }

        // Compare both maps
        return ss.equals(t_map);
    }
}


