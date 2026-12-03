class Solution {
    public int[] nextGreaterElements(int[] nums) {
        Stack<Integer> st = new Stack<>();
        int m = nums.length;
        int[] ans = new int[m];
        for(int i=2*m-1; i>=0; i--){
            while(!st.isEmpty() && st.peek() <= nums[i%m]){
                st.pop();
            }
            if(i < m){
                if(st.isEmpty()){
                    ans[i] = -1;
                }
                else{
                    ans[i] = st.peek();
                }
            }
            st.push(nums[i%m]);
        }
        return ans;
    }
}