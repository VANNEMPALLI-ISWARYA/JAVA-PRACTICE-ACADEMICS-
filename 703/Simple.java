class Node {
  int data;
  Node next;

  Node(int data) {
    this.data = data;
  }
}

public class Simple {
  Node head;

  void insertAtBegin(int data) {
    Node node = new Node(data);
    if (head == null) {
      head = node;
    } else {
      node.next = head;
      head = node;
    }
  }

  void insertAtEnd(int data) {
    Node node = new Node(data);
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

  void insertAtPosition(int data, int pos) {
    Node node = new Node(data);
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

  void insertByValue(int data, int value) {
    Node node = new Node(data);
    if (head.data == value) {
      insertAtBegin(data);
      return;
    }
    Node temp = head;
    while (temp != null && temp.next.data != value) {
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

  void DeletionByValue(int value) {
    if (head == null) {
      System.out.println("not possible");
    }
    if (head.data == value) {
      DeletionAtBegin();
      return;
    }
    Node temp = head;
    while (temp != null && temp.next.data != value) {
      temp = temp.next;
    }
    if (temp.next == null) {
      System.out.println("element is null");
      return;
    }
    if (temp.next.next == null) {
      temp.next = null;
    } else {
      temp = temp.next.next;
    }

  }

  void display() {
    if (head == null) {
      System.out.println("List is empty");
    } else {
      Node temp = head;
      while (temp != null) {
        System.out.print(temp.data + "->");
        temp = temp.next;

      }
    }
  }

  public static void main(String[] args) {
    Simple s = new Simple();
    // s.insertAtBegin(10);
    // s.insertAtBegin(30);
    // s.insertAtBegin(20);
    // s.display();
    s.insertAtEnd(90);
    s.insertAtEnd(50);
    s.insertAtEnd(70);
    s.insertAtEnd(60);
    s.insertAtEnd(40);
    // // s.display();
    // s.insertAtPosition(10,3);

    // s.display();
    // int c=s.CountNodes();
    // System.out.println(c);
    // s.insertByValue(110,50);
    // s.DeletionAtBegin();
    // s.DeletionAtEnd();
    // s.DeletionAtPosition(4);
    s.DeletionByValue(50);
    s.display();
  }
}
