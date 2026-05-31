import java.util.*;
public class MergeSort{
  public static void main(String args[]){
    int num1[]={1,2,3,0,0,0};
    int m=3;
    int num2[]={2,5,6};
     for(int i=0;i<num2.length;i++){
      num1[m+i]=num2[i];
      
     }
      Arrays.sort(num1);
     for(int i=0;i<num1.length;i++){
       System.out.print(num1[i]+" ");
       
     }
     System.out.println();
      HashMap<Integer,Integer> hm=new HashMap<Integer,Integer>();
      for(int i=0;i<num1.length;i++){
        if(hm.containsKey(num1[i])){
          hm.put(num1[i],hm.get(num1[i])+1);
        }
        else{
          hm.put(num1[i],1);
        }
        System.out.println(hm);

      }
    

  }
}