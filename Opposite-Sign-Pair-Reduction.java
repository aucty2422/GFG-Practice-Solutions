/*
Problem: Opposite Sign Pair Reduction
Time Complexity: O(n)
Space Complexity: O(n)
*/

class Solution {
    public ArrayList<Integer> reducePairs(int[] arr) {
        
        Stack<Integer> st = new Stack<>();
        ArrayList<Integer> ans = new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            while(!st.isEmpty() && (st.peek()<0 && arr[i]>0 || st.peek()>0 && arr[i]<0)){
                int absSt = Math.abs(st.peek());
                int absArr = Math.abs(arr[i]);
                if(absSt==absArr){
                    st.pop();
                    arr[i]=0;
                }else if(absSt>absArr){
                    arr[i]=0;
                }else{
                    st.pop();
                }
            }
            if(arr[i]!=0) st.push(arr[i]);
        }
        
        while(!st.isEmpty()){
            ans.add(st.pop());
        }
        Collections.reverse(ans);
        return ans;
    }
}
