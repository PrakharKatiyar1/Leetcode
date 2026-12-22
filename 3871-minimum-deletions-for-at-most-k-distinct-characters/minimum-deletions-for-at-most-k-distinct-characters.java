class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i = 0; i < s.length(); i++){
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0 ) + 1);
        }
        if(map.size() <= k) return 0;
        ArrayList<Integer> ls = new ArrayList<>(map.values());
        Collections.sort(ls);
        int x = map.size() - k;
        int ans = 0;
        for(int i = 0; i < x; i++){
            ans += ls.get(i);
        }
        return ans;
    }
}