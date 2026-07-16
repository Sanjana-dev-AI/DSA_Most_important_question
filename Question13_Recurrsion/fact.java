public class fact{
  public static void dec(int n){
    if(n==1){
      System.out.print(n);
    }
    else{
      System.out.print(n + " ");
      dec(n-1);
      
    }
  }
  public static void printInc(int n){
   
    if(n==1){
      System.out.print(n + " ");
    }
    else{
    printInc(n-1);
    System.out.print(n + " ");
  
    printInc(n-1);
    System.out.print(n + " ");

  }
  }
  public static void main(String args[]){
    int n=3;
    printInc(n);
  }
}