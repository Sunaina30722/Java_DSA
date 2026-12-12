class A {
  public void print(int i, int n) {
    /*int i = 1; i must be passed as arg cuz if not every time func is 
    called i will be set to 1 again if we initialize 1 here*/
    if(i > n) {//in case of 0 also it will directly return since 1>0
      return;
    }
    System.out.println("Hi");
    //i++; standard practice is to directly pass i+1 in recursive call
    print(i+1, n);
  }
  // public void print(int n) {
  //     if (n <= 0) { // Handles 0 and negative inputs safely
  //         return;
  //     }
  //     System.out.println("Hi");
  //     print(n - 1);
  // } this is also possible if we use 1 parameter

}
public class Hi5TimesRecursion {
  public static void main(String[] args) {
    A obj = new A();
    obj.print(1, 5);
  }
}