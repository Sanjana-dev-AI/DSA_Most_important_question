import java.util.*;
public class stacks{
  ArrayList<Integer> list=new  ArrayList<>();
  //push element

    public  void push(int data){


    list.add(data);
    }
    //POP
    public  int pop(int data){
      if(list.isEmpty()){
        return-1;
      }
      int index=list.size()-1;
      int value=list.get(index);
      list.remove(index);
      return value;
    }
    // peak operation
   public  int peek(int data){
    if(list.isEmpty()){
      System.out.println("stack is emplty");
      return -1;
    }
    int index=list.size()-1;
    int ans=(list.get(index));
    return ans;
   }
   public  void display(){
    for(int i=list.size()-1;i>=0;i--){
      System.out.println(list.get(i)+" ");
    }
   }
    
    public static void main(String args[]){
      stacks s=new stacks();

      s.push(10);
      System.out.print("peek element is :");
     int res= s.peek(10);
     System.out.print(res);
     
      System.out.println();
      s.push(20);
      s.push(30);
      s.pop(30);
      s.display();

    }
  
}