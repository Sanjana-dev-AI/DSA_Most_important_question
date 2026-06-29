public class CountPrime{
public static  int isPrime(int n){
  for(int i=2;i<=n/2;i++){
    if(n%i==0){
      return 0;
    }
  }
  return n;
}
  public static void main(String[] args) {
    int n=10;
    if(n==1 ){
     System.out.println(n);
    }
    if(n==0){
      System.out.println(n);
    }
    int count=0;
    for(int i=2;i<=n;i++){
      int ans=isPrime(i);
      if(ans!=0){
        count= count+1;
      }
    }
    System.out.println("count of prime no : " + count);

  }
}