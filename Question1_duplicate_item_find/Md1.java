import java.util.HashMap;
import java.util.Map;
public class Md1{
  public static void main(String[] args){
    int arr[]={1,2,3,4,4,5,6,7,7};
    int n=arr.length;
    Map<Integer,Integer>m=new HashMap<>();
    for(int i=0;i<n;i++){
      if(m.containsKey(arr[i])){
        System.out.println(arr[i]);
      }
      else{
        m.put(arr[i],1);
      }
    }

  }
}