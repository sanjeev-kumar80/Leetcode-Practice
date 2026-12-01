class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer> map=new HashMap<>();

        for(int i=0;i<s.length();i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }

        HashMap<Character,Integer> kap=new HashMap<>();
        for(int i=0;i<t.length();i++){
            kap.put(t.charAt(i),kap.getOrDefault(t.charAt(i),0)+1);
        }

        return map.equals(kap);
    }
}