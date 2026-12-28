/*
Problem: Prefix Evaluation
Time Complexity: O(n)
Space Complexity: O(n)
*/
class Solution {
    public int evaluatePrefix(String[] arr) {
        
        Stack<Integer> st = new Stack<>();
        
        for(int i=arr.length-1; i>=0; i--){
            
            String ch = arr[i];
            
            if(ch.matches("-?\\d+")) st.push(Integer.parseInt(ch));
            
            else{
                
                int a = st.pop();
                int b = st.pop();
                
                if(ch.equals("+")) st.push(a+b);
                else if(ch.equals("-")) st.push(a-b);
                else if(ch.equals("*")) st.push(a*b);
                else if(ch.equals("^")) st.push((int)Math.pow(a,b));
                else if(ch.equals("/")) st.push(Math.floorDiv(a,b));
                
            }
            
        }
        
        return st.pop();
        
    }
}
