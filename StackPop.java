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
      return Integer.MIN_VALUE;//Integer.MIN_VALUE gives the minimum possible value for an integer variable which is used for indicating that the stack is empty.
    }
    return arr[top];
  }
  public int pop() {
    if(isEmpty()) {
      return Integer.MIN_VALUE;//Integer.MIN_VALUE gives the minimum possible value for an integer variable which is used for indicating that the stack is empty.
    }
    return arr[top--];//arr[top] is returned and then top value is decremented by 1
  }
}

public class StackPop {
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

    int topElement = s1.peek();
    if(topElement == Integer.MIN_VALUE) System.out.println("The stack is empty, cannot peek");
    else System.out.println("the top most element in the stack is: " + topElement);

    int poppedElt = s1.pop();
    if(poppedElt == Integer.MIN_VALUE) System.out.println("The stack is empty, cannot pop");
    else System.out.println("The element popped out is : " + poppedElt);
    poppedElt = s1.pop();
    if(poppedElt == Integer.MIN_VALUE) System.out.println("The stack is empty, cannot pop");
    else System.out.println("The element popped out is : " + poppedElt);
    poppedElt = s1.pop();
    if(poppedElt == Integer.MIN_VALUE) System.out.println("The stack is empty, cannot pop");
    else System.out.println("The element popped out is : " + poppedElt);
    poppedElt = s1.pop();
    if(poppedElt == Integer.MIN_VALUE) System.out.println("The stack is empty, cannot pop");
    else System.out.println("The element popped out is : " + poppedElt);
  }
}