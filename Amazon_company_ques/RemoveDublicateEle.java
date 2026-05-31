public class RemoveDublicateEle{
public static void main(String[] args){
int num[]={0,1,2,2,3,3,4,4,4,4,5,5,6,7,18,18,18,20,20};
int n=num.length;
int count=1;
for(int i=0;i<n-1;i++){
  if(num[i]<num[i+1]){
    count++; 
    if(i==0){
      System.out.print(num[i]+" ");
    }
    System.out.print(num[i+1]+" ");
  }
}
System.out.println(" ");
System.out.println(count);
}
}