class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        char[] chars = s.toCharArray();
        for(int i = 0;i<chars.length;i++){
            if(st.isEmpty()){
                st.push(chars[i]);
            }else if(Math.abs(chars[i] - st.peek()) == 1 || Math.abs(chars[i] - st.peek()) == 25){
                st.pop();
            }else{
                st.push(chars[i]);
            }
        }
        StringBuilder res = new StringBuilder();
        while(!st.isEmpty()){
            res.append(st.pop());
        }
        return res.reverse().toString();
    }
}