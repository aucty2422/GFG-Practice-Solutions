/*
Problem; Postfix Evaluation
Time Complexity: O(n)
Space Complexity: O(n)
*/
class Solution {
    public int evaluatePostfix(String[] arr) {

        Stack<Integer> st = new Stack<>();

        for(int i = 0; i < arr.length; i++) {

            String ch = arr[i];

            if(ch.matches("-?\\d+")) {
                st.push(Integer.parseInt(ch));
            }
            else {
                int a = st.pop();
                int b = st.pop();

                if(ch.equals("+")) st.push(b + a);
                else if(ch.equals("-")) st.push(b - a);
                else if(ch.equals("*")) st.push(b * a);
                else if(ch.equals("/")) st.push(Math.floorDiv(b, a));
                else if(ch.equals("^")) st.push((int)Math.pow(b, a));
            }
        }

        return st.pop();
    }
}
