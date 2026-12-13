class Solution {
    public boolean isValid(String s) {
    Stack<Character> st=new Stack();
    for(int i=0;i<s.length();i++){
       char ch=s.charAt(i);
        if("{[(".indexOf(ch)>=0){
            st.push(ch);
        }else{
            if(st.empty()){
                return false;
            }
            char ch2=st.pop();
            if(ch2=='('&&ch!=')'){
                return false;
               
            }
             if(ch2=='['&&ch!=']'){
                return false;
                
            } if(ch2=='{'&&ch!='}'){
                return false;

            }
        }
    }
    if(!st.isEmpty())return false;

    return true;
    }
}