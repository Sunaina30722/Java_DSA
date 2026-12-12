class A {
  public void print(int i,int n) {
    if(i < 1) return;
    print(i-1, n);
    System.out.println(i);
  }
}
public class BacktrackingOneToN {
  public static void main(String[] args) {
    A obj = new A();
    obj.print(5,5);
  }
}