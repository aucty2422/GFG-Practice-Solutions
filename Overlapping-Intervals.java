/*
Problem: Overlapping Intervals
Time Complexity: O(n * log n)
Space Complexity: O(n)
*/

class Solution {
    public ArrayList<ArrayList<Integer>> mergeOverlap(int[][] arr) {
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
        
        Arrays.sort(arr,(a,b)-> Integer.compare(a[0],b[0]));
        
        list.add(new ArrayList<>(Arrays.asList(arr[0][0],arr[0][1])));
      
        for(int i=1;i<arr.length;i++){
            ArrayList<Integer> last = list.get(list.size()-1);
          
            if(arr[i][0]<=last.get(1)){
                last.set(0,Math.min(last.get(0),arr[i][0]));
                last.set(1,Math.max(last.get(1),arr[i][1]));
            }else{
                list.add(new ArrayList<>(Arrays.asList(arr[i][0],arr[i][1])));
            }
        }
        return list;
        
    }
}
