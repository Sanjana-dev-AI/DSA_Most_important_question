public class spy_no{
  public static void main(String args[]){
    int n=123;
    int num=n;
    int sum=0;
    int mul=1;
    while(n>0){
      int Ld=n%10;
      sum=sum+Ld;
      mul=mul*Ld;
      n=n/10; 
    }
    if(sum==mul){
      System.out.print("no is spy "+ num);
    }
    else{
      System.out.print("no is not spy "+ num);

    }
  }
}