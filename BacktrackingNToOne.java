class A {
  public void print(int n,int i) {
    if(n < i) return;
    print(n, i+1);
    System.out.println(i);
  }
}
public class BacktrackingNToOne {
  public static void main(String[] args) {
    A obj = new A();
    obj.print(5,1);
  }
}