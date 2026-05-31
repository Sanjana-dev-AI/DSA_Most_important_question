public class Que3{
  public static void main(String args[]){
    int num[]={1,1,2,2,2,3,3,4};
    int i=0;
    for(int j=1;j<num.length;j++){
      if(num[i]<num[j]){
        i++;
        int temp=num[i];
        num[i]=num[j];
        num[j]=temp;
      }
    }
    System.out.println(i+1); 
    for(int k=0;k<=i;k++){
      System.out.print(num[k]+" ");
    }
  }
}