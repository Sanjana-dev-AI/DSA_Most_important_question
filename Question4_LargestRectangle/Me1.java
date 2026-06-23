public class Me1{
  public static int largestRectangle(int height[]){
    int  maxArea=0;
    for(int i=0;i<height.length;i++){
      int minHt=height[i];
      for(int j=i;j<height.length;j++){
        minHt=Math.min(minHt,height[j]);
        int width=j-i+1;
        int area=minHt*width;
        maxArea=Math.max(maxArea,area);
    }
  }
    return maxArea;
  }
  public static void main(String args[]){
    int height[]={2,1,5,6,2,3};
    int n=height.length;
    System.out.println(largestRectangle(height));

  }
  
}