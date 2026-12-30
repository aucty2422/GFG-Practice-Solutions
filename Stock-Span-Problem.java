/*
Problem: Stock Span Problem
Time Complexity: O(n)
Space Complexity: O(n)
*/

class Pair{
    int first,second;
    Pair(int first,int second){
        this.first = first;
        this.second = second;
    }
}
class Solution {
    public ArrayList<Integer> calculateSpan(int[] arr) {
        Stack<Pair> st = new Stack<>();
        ArrayList<Integer> ans = new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            int span = 1;
            while(!st.isEmpty() && st.peek().first <= arr[i]){
                span+=st.pop().second;
            }
            ans.add(span);
            st.push(new Pair(arr[i],span));
        }
        
        return ans;
        
    }
}
