class A {
  public void sumOfNNumbers(int i, int sum) {
    if(i < 1) {
      System.out.println(sum);
      return;
    }
    sumOfNNumbers(i-1, sum+i);
  }
}
public class SumParameterizedRecursion {
  public static void main(String[] args) {
  A obj = new A();
  int sum = 0;
  obj.sumOfNNumbers(3, sum);
  }
}