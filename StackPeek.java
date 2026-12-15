class Stack {
  private int top;
  private int maxSize;
  private int[] arr;
  public Stack(int maxSize) {
    this.top = -1;
    this.maxSize = maxSize;
    arr = new int[maxSize];
  }
  public boolean isFull() {
    return (top>= maxSize-1);
  } 
  public boolean isEmpty() {
    return top<0;
  }
  public boolean push(int data) {
    if(isFull()) return false;
    arr[++top] = data;
    return true;
  }
  public void display() {
    for(int i = top; i>=0; i--) {
      System.out.println(arr[i]);
    }
  }
  public int peek() {
    if(isEmpty()) {
      System.out.println("Stack is empty, no elements to display");
      return -1;
    }
    return arr[top];
  }
}

public class StackPeek {
  public static void main(String[] args) {
    Stack s1 = new Stack(3);
    if(s1.push(2)) System.out.println("Pushed successfully");
    else System.out.println("Stack is full cannot push");
    if(s1.push(3)) System.out.println("Pushed successfully");
    else System.out.println("Stack is full cannot push");
    if(s1.push(4)) System.out.println("Pushed successfully");
    else System.out.println("Stack is full cannot push");
    if(s1.push(5)) System.out.println("Pushed successfully");
    else System.out.println("Stack is full cannot push");
    s1.display();
    System.out.println("the top most element in the stack is: " + s1.peek());

  }
}