public class que1{
  public static void main(String args[]){
    int n1=18;
    int n2=12;
    int ans=0;
   
    for(int i=1;i<=n1;i++){
      if(n1%i==0 && n2%i==0){  
        ans=i;
      }
       
    }
   System.out.println(ans);
   int LCM=n1*n2/ans;
   System.out.println(LCM);
  }
}
