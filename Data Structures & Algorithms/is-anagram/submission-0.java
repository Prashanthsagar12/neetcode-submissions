class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        char [] u=s.toCharArray();
        char [] v=t.toCharArray();
        Arrays.sort(u);
        Arrays.sort(v);

        return Arrays.equals(u,v);
        
    }
}