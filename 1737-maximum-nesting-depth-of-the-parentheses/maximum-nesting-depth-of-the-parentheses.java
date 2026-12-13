class Solution {
    public int maxDepth(String s) {
        Stack<Character> st=new Stack<>();
        int count=0;
        int max=0;
        for(char ch:s.toCharArray()){
            if(ch=='('){
                st.push(ch);
                count++;
            }else if(ch==')'){
                st.pop();
                count--;
            }
            max=Math.max(max,count);
        }
        return max;
    }
}