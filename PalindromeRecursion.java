class A {
  public boolean checkPalindrome(String str, int i) {
    int n = str.length();
    if(i >= n/2) return true;
    if(str.charAt(i) != str.charAt(n-i-1)) return false;
    return checkPalindrome(str, i+1);
  }
}
public class PalindromeRecursion {
  public static void main(String[] args) {
    A obj = new A();
    String str = "pop";
    if(obj.checkPalindrome(str, 0)) {
      System.out.println("Palindrome");
    } else {
      System.out.println("Not Palindrome");
    }
  }
}