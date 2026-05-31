public class Que1{
  public static  void mergeSort(int num1[],int num2[],int m,int n){
    int i=m-1;
    int j=n-1;
    int x=m+n-1;
    while(i>=0 && j>=0){
      if(num1[i]>num2[j]){
        num1[x]=num1[i];
        x--;i--;
      }
      else{
        num1[x]=num2[j];
        x--;j--;
      }
    }
    while(j>=0){
      num1[x]=num2[j];
      x--;j--;
    }

  }
  public static void main(String args[]) {
  int num1[]={1,2,3,4,5,0,0,0,0,0};
  int num2[]={6,7,8,9,10};
  int m=5;
  int n=num2.length;
  
  mergeSort(num1,num2,m,n);
  for(int i=0;i<m+n;i++){
    System.out.print(num1[i]+" ");
  }

  }
}