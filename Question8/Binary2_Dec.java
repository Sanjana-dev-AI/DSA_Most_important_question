public class Binary2_Dec {
  public static void binarytoDec(int n){
    int mynum=n;
    int pow =0;
    int dec=0;
    while(n>0){
      int lastDegit=n%10;
      dec=dec+(lastDegit*(int)Math.pow(2,pow));
      pow++;
      n=n/10;
    }
    System.out.println("binary no is: "+mynum+" converted decimal no is: "+dec);
  }
  public static void decimal2Bin(int n){
    int pow=0;
    int bin=0;
    int mynum=n;
    while(n>0){
      int rem=n%2;
      bin=bin+(rem*(int)Math.pow(10,pow));
      pow++;
      n=n/2;
    }
    System.out.println("Decimal no is: "+mynum+" converted Binary no is: "+bin);
  }
  public static void main(String args[]){
    int n=1001;
    binarytoDec(n);
    decimal2Bin(9);

  }


}