
public class addEnd {
    public static Node addEnd(Node head, int val){

        Node newNode = new Node(val);

        if(head == null){
            return newNode;
        }
          Node temp = head;
           while(temp.next != null){
            temp = temp.next;
        }
        temp.next = newNode;
        newNode.prev = temp;
           return head;

    }
    public static void  print(Node head){
        Node temp = head;

        while(temp != null){
            System.out.println(temp.val);
            temp = temp.next;
        }

    }

    public static void main(String[] args) {

        Node first = new Node(10);
        Node second = new Node(20);
        Node third = new Node(30);
        Node fourth = new Node(40);

        first.next = second;
        second.prev = first;

        second.next = third;
        third.prev = second;

        third.next = fourth;
        fourth.prev = third;

        Node head = first;

       head = addEnd(head, 50);
       print(head);
    }
}
