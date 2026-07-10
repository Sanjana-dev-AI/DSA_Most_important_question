public class MaxSubArray{
public static void main(String args[]){
int arr[]={-2, -3, 4, -1, -2, 1, 5, -3};
int MaxSum=arr[0];
int currSum=arr[0];
for(int i=1;i<arr.length;i++){
currSum=Math.max(arr[i],currSum+arr[i]);
MaxSum=Math.max(MaxSum,currSum);
}System.out.println(MaxSum);

}
}