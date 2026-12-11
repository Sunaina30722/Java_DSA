class SinglyLinkedList {
  private Node head;
  private Node tail;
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
    private Node next;//by default points to null
    public Node(int data) {
      this.data = data;
    }
    public void setData(int data) {
      this.data = data;
    }
    public int getData(int data) {
      return data;
    }
    public void setNext(Node next) {
      this.next = next;
    }
    public Node getNext(Node next) {
      return next;
    }
  }
  // public static void main(String[] args) {
  //   SinglyLinkedList list1 = new SinglyLinkedList();
  //   Node firstNode = new Node(10);
  //   Node secondNode = new Node(20);
  //   Node thirdNode = new Node(30);
  //   Node fourthNode = new Node(40);
  //   list1.setHead(firstNode);
  //   firstNode.setNext(secondNode);
  //   secondNode.setNext(thirdNode);
  //   thirdNode.setNext(fourthNode);
  //   list1.setTail(fourthNode);
  // }
}
public class SLL {
  public static void main(String[] args) {
    SinglyLinkedList list1 = new SinglyLinkedList();
    /*since node is nested static class in SinglyLinked list class
     we need to use SinglyLinkedList.Node(since we used static keyword
     we need to use class name instead of the obj name i.e list1 to 
     refer to the inner class i.e, Node)
    */
    SinglyLinkedList.Node firstNode = new SinglyLinkedList.Node(10);
    SinglyLinkedList.Node secondNode = new SinglyLinkedList.Node(20);
    SinglyLinkedList.Node thirdNode = new SinglyLinkedList.Node(30);
    SinglyLinkedList.Node fourthNode = new SinglyLinkedList.Node(40);
    list1.setHead(firstNode);
    firstNode.setNext(secondNode);
    secondNode.setNext(thirdNode);
    thirdNode.setNext(fourthNode);
    list1.setTail(fourthNode);
  }
}