public class reverseStr{
  public static void main(String args[]){
    String str= "Sanjana  chauhan";
    int n=str.length();
    for(int k=n/2;k<=n-1;k++ ){
      char ch1=str.charAt(k);
      System.out.print(ch1);
    }
    System.out.print(" ");
    for(int k=0;k<=n/2;k++){
      char ch2=str.charAt(k);
      System.out.print(ch2);
    }
  }
}