/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        
        if(head == null) {
            return null;
        }

        int idx = 0;

        // 
        Node temp = head;
        while(temp != null) {
            Node newNode = new Node(temp.val);
            newNode.next = temp.next;
            temp.next = newNode;
            temp = newNode.next;
        }

        temp = head;
        while(temp != null) {
            Node newNode = temp.next;
            newNode.random = (temp.random != null) ? temp.random.next : null;
            temp = newNode.next;
        }

        Node newHead = head.next;
        Node l1 = head;
        Node l2 = l1.next;
        
        while(l1 != null) {
            Node newNode = l2;
            l1.next = newNode.next;
            l2.next = (l1.next != null) ? l1.next.next : null;
            l1 = l1.next;
            l2 = l2.next;
        }
        
        return newHead;
    }
}
