class A {
  public int[] reverse(int[] arr1) {
    int ptr1 = 0;
    int ptr2 = arr1.length - 1;
    for(ptr1 = 0;ptr1 <= ptr2 ;ptr1++) {
      int temp = arr1[ptr1];
      arr1[ptr1] = arr1[ptr2];
      arr1[ptr2] = temp;
      ptr2--;
    }
    return arr1;
  }
}
public class ReverseArray {
  public static void main(String[] args) {
    A obj = new A();
    int[] arr1 = {2,3,4,5,6,7};
    arr1 = obj.reverse(arr1);
    for(int i = 0; i<=arr1.length - 1; i++) {
      System.out.println(arr1[i]);
    }
  }
}