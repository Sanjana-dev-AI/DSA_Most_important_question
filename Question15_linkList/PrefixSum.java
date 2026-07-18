public class PrefixSum{
  public static void main(String args[]){
    int nums[]={1,3,9,10};
    int n=nums.length;
    int preFix[]=new int[n];

    preFix[0]=nums[0];
    System.out.print(preFix[0]+" ");
    
    for(int i=1;i<n;i++){
       preFix[i]=preFix[i-1]+nums[i];
       System.out.print(preFix[i]+" ");
    }
    
  }
}