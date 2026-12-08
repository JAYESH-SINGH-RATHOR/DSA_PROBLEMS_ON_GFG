/* Structure of linked list Node
class Node{
    int data;
    Node next;

    Node(int x){
        data = x;
        next = null;
    }
}
*/
class Solution {
    public Node addOne(Node head) {
        // code here.
        if(head == null){
            return new Node(1);
        }

        int size = 0;
        Node temp = head;
        while(temp != null){
            temp = temp.next;
            size++;
        }
        temp = head;
        for(int i = 0; i < size - 1; i++){
            temp = temp.next;
        }
        temp.data = temp.data + 1;
        while(temp.data == 10){
            temp.data = 0;
            if(temp == head){
                Node newNode = new Node(1);
                newNode.next = head;
                return newNode;
            }
            Node prev = head;
            while(prev.next != temp){
                prev = prev.next;
            }
            prev.data = prev.data + 1;
            temp = prev;
        }
        return head;
    }
}