public class Freq{
  public static void main(String args[]){
    int nums[]={1,1,2,3,3,4,5};
      int n=nums.length;
      int count[]=new int[n];
      for(int i=0;i<n;i++){
        count[nums[i]]++;
      }
      for(int i=0;i<n;i++){
        if(count[i]>=2){
          System.out.print(nums[i]+" ");
        }
      }

      }
    
  }
