class A {
  public int[] reverse(int[] arr1,int left,int right) {
    if(left >= right) {
      return arr1;
    }
    int temp = arr1[left];
    arr1[left] = arr1[right];
    arr1[right] = temp;
    return reverse(arr1, left+1, right-1);
  }
}
public class ReverseArrayRecursion2Ptr {
  public static void main(String[] args) {
    A obj = new A();
    int[] arr1;
    arr1 = new int[]{1, 2, 3, 4};
    arr1 = obj.reverse(arr1, 0, arr1.length - 1);
    for(int i = 0; i<=arr1.length - 1; i++) {
      System.out.println(arr1[i]);
    }
  }
}