class Queue {
  private int front, rear, maxSize;
  private int[] arr;

  public Queue(int maxSize) {
    this.front = 0;
    this.rear = -1;
    this.maxSize = maxSize;
    arr = new int[this.maxSize];
  }

  public boolean isFull() {
    return (rear==maxSize-1);
  }

  public boolean isEmpty() {
    return front > rear;
  }

  public boolean enqueue(int data) {
    if(isFull()) return false;
    arr[++rear] = data;
    return true;
  }

  public void display() {
    if(isEmpty()) {
      System.out.println("Queue is empty");
    } else {
      System.out.println("Queue elements are: ");
      for(int i = front; i <= rear; i++) {
        System.out.println(arr[i]);
      }
    }
  }

  public int dequeue() {
    if(isEmpty()) {
      return Integer.MIN_VALUE;
    } else {
      int delElt = arr[front];
      front++;
      return delElt;
    }
  }
}

public class Dequeue {
  public static void main(String[] args) {
    Queue q1 = new Queue(4);
    if(q1.enqueue(4)) System.out.println("element added successfully");
    else System.out.println("The queue is full cannot add elements");
    if(q1.enqueue(5)) System.out.println("element added successfully");
    else System.out.println("The queue is full cannot add elements");
    if(q1.enqueue(6)) System.out.println("element added successfully");
    else System.out.println("The queue is full cannot add elements");
    if(q1.enqueue(7)) System.out.println("element added successfully");
    else System.out.println("The queue is full cannot add elements");
    if(q1.enqueue(8)) System.out.println("element added successfully");
    else System.out.println("The queue is full cannot add elements");
    q1.display();
    int delElt = q1.dequeue();
    if(delElt != Integer.MIN_VALUE) System.out.println(delElt + " element deleted");
    else System.out.println("cannot perform dequeue");
  }
}