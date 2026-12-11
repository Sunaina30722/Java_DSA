class SinglyLinkedList {
  private Node head;
  private Node tail;
  
  public void addFirst(int data) {
    Node newNode = new Node(data);
    
    if(this.getHead() == null) {
      this.setHead(newNode);
      this.setTail(newNode);
    }
    else {
    newNode.setNext(this.getHead());
    this.setHead(newNode);
    }
  }

  public void setHead(Node head) {
    this.head = head;
  }
  public Node getHead() {
    return head;
  }
  public void setTail(Node tail) {
    this.tail = tail;
  }
  public Node getTail() {
    return tail;
  }
  public static class Node {
    private int data;
    private Node next;
    public Node(int data) {
      this.data = data;
    }
    public void setData(int data) {
      this.data = data;
    }
    public int getData() {
      return data;
    }
    public void setNext(Node next) {
      this.next = next;
    }
    public Node getNext() {
      return next;
    }
  }
}
public class AddAtStartSLL {
  public static void main(String[] args) {
    SinglyLinkedList list1 = new SinglyLinkedList();
    SinglyLinkedList.Node firstNode = new SinglyLinkedList.Node(10);
    SinglyLinkedList.Node secondNode = new SinglyLinkedList.Node(20);
    SinglyLinkedList.Node thirdNode = new SinglyLinkedList.Node(30);
    SinglyLinkedList.Node fourthNode = new SinglyLinkedList.Node(40);
    list1.setHead(firstNode);
    firstNode.setNext(secondNode);
    secondNode.setNext(thirdNode);
    thirdNode.setNext(fourthNode);
    list1.setTail(fourthNode);

    list1.addFirst(5);
    // Print the list to verify: 5 -> 10 -> 20 -> 30 -> 40 -> null
    SinglyLinkedList.Node temp = list1.getHead();
    while (temp != null) {
      System.out.print(temp.getData() + " -> ");
      temp = temp.getNext();
    }
    System.out.println("null");
  }
}