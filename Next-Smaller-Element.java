/*
Problem: Next Smaller Element
Time Complexity: O(n)
Space Complexity: O(n)
*/

class Solution {
    static ArrayList<Integer> nextSmallerEle(int[] arr) {
        
        Stack<Integer> st = new Stack<>();
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=arr.length-1;i>=0;i--){
            while(!st.isEmpty() && st.peek()>=arr[i]){
                st.pop();
            }
            if(st.isEmpty()) list.add(-1);
            else list.add(st.peek());
            st.push(arr[i]);
            
        }
        Collections.reverse(list);
        return list;
        
    }
}
