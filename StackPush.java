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
  public boolean push(int data) {
    if(isFull()) return false;
    arr[++top] = data;
    return true;
  }
}
public class StackPush {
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

  }
}