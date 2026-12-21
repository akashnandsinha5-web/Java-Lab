class Solution {
    public String removeDuplicates(String s) {
        Stack<character> stack = new Stack();

        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(!st.empty() && st.peek() == ch){
                st.pop();
            }else {
                st.push(ch);A
            }
            }
            String ans = "";
            while(!st.empty()){
                ans = st.pop() + ans;
        }
        return ans;

    }
}
