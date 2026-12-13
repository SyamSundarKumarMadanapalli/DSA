class Solution {
    public String replaceDigits(String s) {
        // StringBuilder st = new StringBuilder();

        // int i = 1; 
        // int n = s.length();
        // while(i < n){
        //     st.append(s.charAt(i - 1));
        //     char c = (char)(s.charAt(i - 1) + (s.charAt(i) - '0'));
        //     st.append(c);
        //     i += 2;
        // }

        // if((n & 1) == 1) st.append(s.charAt(i - 1));

        // return st.toString();

        char[] ch = s.toCharArray();

        for(int i = 1; i < ch.length; i += 2){
            int count = ch[i] - '0';
            ch[i] = (char)(ch[i - 1] + count);
        }

        return new String(ch);
    }
}