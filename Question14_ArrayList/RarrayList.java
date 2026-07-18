import java.util.*;




public class RarrayList{
  public static void RarrList(ArrayList<Integer> list){
  int end=list.size()-1;
  for(int i=0;i<list.size()/2;i++){
    int temp=list.get(i);
    list.set(i, list.get(end));
    list.set(end, temp);
    end--;
  }
  }
  public static void MAx(ArrayList<Integer> list){
    int max=Integer.MIN_VALUE;
    for(int i=0;i<list.size();i++){
      if(list.get(i)>max){
        max=list.get(i);
      }
    }
    System.out.println("Max value is: "+max);
  }
  public static void sort(ArrayList<Integer>list,int start, int end,int key){
    
    while(start<=end){
      int mid=start+(end-start)/2;
      if(list.get(mid)==key){
        System.out.print("no is found at index: "+mid);
        return;
      }
      else if(list.get(mid)<key){
       start=mid+1;
      }
     else{
      end=mid-1;
     }
     
    }
    System.out.print("no is not found in the list");
  }
  public static void main(String[] args) {
    ArrayList<Integer> list=new ArrayList<>();
    list.add(6);
    list.add(8);
    list.add(9);
    list.add(14);
    int key=8;
    for(int i=list.size()-1;i>=0;i--){
      System.out.print(list.get(i)+" ");
    }
    System.out.println();
    RarrList(list);
    for(int i=0;i<list.size();i++){
      System.out.print(list.get(i)+" ");
    }
    System.out.println();
    MAx(list);
    sort(list,0,list.size()-1,key);
       
    }
  }

