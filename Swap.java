class Swap {
  public static void main(String[] args) {
    System.out.println("Before: a=10 b=20");
    int a = 10, b = 20;
    a = a + b; 
    b = a - b; 
    a = a - b;  
    System.out.println("After:  a=" + a + " b=" + b);
  }
}
