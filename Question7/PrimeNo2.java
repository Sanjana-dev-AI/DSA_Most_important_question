public class PrimeNo2{
  public static boolean isPrime(int n){
   boolean is_prime=true;
   for(int i=2;i<=Math.sqrt(n);i++){
     if(n%i==0){
       is_prime=false;
       break;
     }
   }
   return is_prime;
  }
  public static void main(String args[]){
    boolean ans=isPrime(8);
    System.out.println(ans);
  }
}