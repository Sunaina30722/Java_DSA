class A {
  public int sumOfNNumbers(int n) {
    if(n < 1) return 0;
    return n+sumOfNNumbers(n-1);
  }
}
public class SumReturnRecursion {
  public static void main(String[] args) {
    A obj = new A();
    System.out.println(obj.sumOfNNumbers(3));
  }
}