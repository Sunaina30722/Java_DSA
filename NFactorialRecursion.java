class A {
  public int factorial(int n) {
    if(n <= 1) return 1;
    return n*factorial(n-1);
  }
}
public class NFactorialRecursion {
  public static void main(String[] args) {
    A obj = new A();
    System.out.println(obj.factorial(4));
  }
}