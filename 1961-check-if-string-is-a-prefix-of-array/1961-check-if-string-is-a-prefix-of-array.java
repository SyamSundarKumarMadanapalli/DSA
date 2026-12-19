class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int ini = 0;

        for(int i = 0; i < words.length; i++){
            int size = words[i].length();

            if(ini + size > s.length()) return false;
            if(!words[i].equals(s.substring(ini, ini + size))) return false;

            ini += size;
            if(ini >= s.length()) break;
        }

        if(ini < s.length()) return false;
        return true;
    }
}