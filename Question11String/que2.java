public class que2{
  public static void main(String args[]){
    int n1=12;
    int n2=18;
    int ans=0;
    for(int i=6;i<n1+n2*10;i++){
      if((n1)%i==0 && (n2)%i==0){
      int n11=n1*2;
      int n22=n2*2;
         ans=n1;
         break;
      }
    }
    System.out.print(ans);
  }
}