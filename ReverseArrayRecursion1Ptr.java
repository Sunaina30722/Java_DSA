class A {
  public int[] reverse(int[] arr1,int i) {
    int n = arr1.length;
    if(i >= n/2) {
      return arr1;
    }
    int temp = arr1[i];
    arr1[i] = arr1[n-i-1];
    arr1[n-i-1] = temp;
    return reverse(arr1, i+1);
  }
}
public class ReverseArrayRecursion1Ptr {
  public static void main(String[] args) {
    A obj = new A();
    int[] arr1;
    arr1 = new int[]{1, 2, 3, 4};
    arr1 = obj.reverse(arr1, 0);
    for(int i = 0; i<=arr1.length - 1; i++) {
      System.out.println(arr1[i]);
    }
  }
}