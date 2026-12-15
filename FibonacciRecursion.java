class A {
  public int fibonacci(int n) {
    if(n<=1) return n;//since 0th elt is 0 and 1st elt is 1
    return fibonacci(n-1) + fibonacci(n-2);
  }
}
public class FibonacciRecursion {
  public static void main(String[] args) {
    A obj = new A();
    int n = 6;
    for(int i = 0; i<=n-1; i++) {
      System.out.println(obj.fibonacci(i));
    }
  }
}