// Online Java Compiler
// Use this editor to write, compile and run your Java code online
class Node {
    String name;
    Node next;

    Node(String name) {
        this.name = name;
        this.next = null;
    }
}

public class Sample {
    Node head;

    void insertAtBegin(String name) {
        Node Node = new Node(name);
        if (head == null) {
            head = Node;
        } else {
            Node.next = head;
            head = Node;
        }
    }

    void insertAtEnd(String name) {
        Node node = new Node(name);
        if (head == null) {
            head = node;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;

            }
            temp.next = node;
        }
    }

    void insertAtPosition(String name, int pos) {
        Node node = new Node(name);
        int count = CountNodes();
        if (pos > count || pos < 0) {
            System.out.println("invalid");
        } else {
            Node temp = head;
            for (int i = 0; i < pos - 1; i++) {
                temp = temp.next;
            }
            node.next = temp.next;
            temp.next = node;
        }
    }

    int CountNodes() {
        Node temp = head;
        int count = 0;
        while (temp != null) {
            count++;
            temp = temp.next;

        }
        return count;

    }

    void insertByValue(String name, String value) {
        Node node = new Node(name);
        if (head.name == value) {
            insertAtBegin(name);
            return;
        }
        Node temp = head;
        while (temp != null && temp.next.name != value) {
            temp = temp.next;
        }
        if (temp.next == null) {
            System.out.println("element is null");
        } else {
            node.next = temp.next;
            temp.next = node;
        }

    }

    void DeletionAtBegin() {
        if (head == null) {
            System.out.println("not possible");
        }
        if (head.next == null) {
            head = null;
        } else {
            head = head.next;
        }
    }

    void DeletionAtEnd() {
        if (head == null) {
            System.out.println("not possible");
        }
        if (head.next == null) {
            head = null;
        } else {
            Node temp = head;
            while (temp.next.next != null) {
                temp = temp.next;

            }
            temp.next = null;
        }
    }

    void DeletionAtPosition(int pos) {
        if (head == null) {
            System.out.println("not possible");
        }
        int count = CountNodes();
        if (pos > count || pos < 0) {
            System.out.println("invalid");
        }
        if (pos == 1) {
            DeletionAtBegin();
        }
        if (pos == count) {
            DeletionAtEnd();
        } else {
            Node temp = head;
            for (int i = 1; i < pos - 1; i++) {
                if (temp == null)
                    return;
                temp = temp.next;
            }
            temp.next = temp.next.next;
        }
    }

    // void DeletionByValue(int value){
    // if(head==null){
    // System.out.println("not possible");
    // }
    // if(head.data==value){
    // DeletionAtBegin();
    // return;
    // }
    // Node temp=head;
    // while(temp!=null && temp.next.data!=value ){
    // temp=temp.next;
    // }
    // if(temp.next==null){
    // System.out.println("element is null");
    // return;
    // }
    // if(temp.next.next==null){
    // temp.next=null;
    // }
    // else{
    // temp=temp.next.next;
    // }

    // }

    void display() {
        if (head == null) {
            System.out.println("train is empty");
        } else {
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.name + "->");
                temp = temp.next;

            }
        }
    }

    public static void main(String[] args) {
        Sample s = new Sample();
        s.insertAtBegin("pantry");
        s.insertAtBegin("sleeper");
        s.insertAtBegin("genral");
        s.insertAtBegin("AC");
        // s.display();
        // s.insertAtEnd("pantry");
        // s.insertAtEnd("sleeper");
        // s.insertAtEnd("genral");
        // s.insertAtEnd("Ac");
        // s.display();
        // s.insertAtPosition("sleeper",3);
        // s.display();
        s.insertByValue("AC", "pantry");
        s.display();
    }
}
