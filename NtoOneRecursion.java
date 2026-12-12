class A {
  public void print(int n,int i) {
    if(n < i) return;
    System.out.println(n);
    print(n-1, i);
  }
}
public class NtoOneRecursion {
  public static void main(String[] args) {
    A obj = new A();
    obj.print(5,1);
  }
}