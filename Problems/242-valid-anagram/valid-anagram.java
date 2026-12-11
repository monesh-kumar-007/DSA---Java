class Solution {
    public boolean isAnagram(String s, String t) {
        // If both strings not equal with their lengths...
        if(s.length() != t.length()) {
            return false;
        }

        // Storing Char and its frequency of String s...
        Map<Character, Integer> map = new HashMap<>();

        for(char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Decrementing each char frequency... So, that if all char freq gets 0, then -> anagram...
        for(char ch : t.toCharArray()) {
            Integer count = map.get(ch);
            
            // If char not present or already its freq. at 0...
            if(count == null || count == 0) {
                return false;
            }

            // Decrementing...
            map.put(ch, count - 1);
        }

        return true;
    }
}