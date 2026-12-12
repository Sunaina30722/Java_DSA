class A {
  public void print(int i,int n) {
    if(i > n) return;
    System.out.println(i);
    print(i+1, n);
  }
}
public class OneToNRecursion {
  public static void main(String[] args) {
    A obj = new A();
    obj.print(1,5);
  }
}