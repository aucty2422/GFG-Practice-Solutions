/*
Problem: Add 1 to a Linked List Number
Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    public Node addOne(Node head) {
        // reverse linkedlist
        Node back = null;
        Node temp = head;
        while(temp!=null){
            Node front = temp.next;
            temp.next=back;
            back=temp;
            temp=front;
        }
        
        //add 1 to newHead which is "back"
        
        int carry = 1;
        temp = back;
        Node prev = null;
        while(temp!=null){
            if(carry==0) break;
            int sum =temp.data +carry;
            temp.data = sum%10;
            carry=sum/10;
            prev = temp;
            temp=temp.next;
        }
        if(carry>0) prev.next=new Node(carry);
        
        //reverse again
        Node newBack = null;
        temp=back;
        while(temp!=null){
            Node front = temp.next;
            temp.next=newBack;
            newBack=temp;
            temp=front;
        }
        
        return newBack;
        
    }
}
