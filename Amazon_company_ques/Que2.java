import java.util.*;
public class Que2{
  public static void main(String args[]) {
    int num[]={1,2,3,13,3,4,5,6};
    int n=num.length;
    HashMap<Integer ,Integer> hm=new HashMap <>();
    for( int i=0;i<num.length;i++){
      if(hm.containsKey(num[i])){
        hm.put(num[i],hm.get(num[i])+1);
      }
      else{
        hm.put(num[i],1);
      }
    }
    System.out.println(hm);
    System.out.println(hm.size());
  }
}