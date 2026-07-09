public class RainTrapWater{
  public static void main(String args[]){
    int height[]={4,2,0,6,3,2,5};
    int n=height.length;


    // cal left max base
    int leftMax[]=new int[n];
    leftMax[0]=height[0];
    for(int i=1;i<n;i++){
      leftMax[i]=Math.max(leftMax[i-1],height[i]);
    }

   // calculate  RightMAx
   int RightMax []= new int[n];
   RightMax[n-1]=height[n-1];
   for(int i=n-2;i>=0;i--){
    RightMax[i]=Math.max(RightMax[i+1],height[i]);
   }
   // cal rain water
   int ans=0;
   for(int i=0;i<n;i++){
    int waterLevel=Math.min(leftMax[i],RightMax[i]);
    int res=waterLevel-height[i];
    ans=ans+res;

    
   }
   System.out.println(ans);

  }
}