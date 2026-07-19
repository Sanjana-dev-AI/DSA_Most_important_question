
  public  class stackss{
    int arr[]=new int[5];
    int top =-1;
   


    // push operation  of stacks using array
    public  void push(int data){
      if(top==arr.length-1){
        System.out.println("Stack is full");
        return;
      }
     top++;
     arr[top]=data;
    }
    // pop operation of stacks using array
    public int pop(int data){
      if(top==-1){
        System.out.println("Stack is empty");
        return -1;
      }
     int value=arr[top];
     top--;
     return value;
    }
    

    // peek operation of stack using array

    public void  peek(int data){
      if(top==-1){
        System.out.println("Stack is empty");
        return;
      }
      System.out.println(arr[top]);

    }


    public void show(){
      for(int i=arr.length-1;i>=0;i--){
        System.out.print(arr[i]+" ");
      }
    }
    public static void main(String args[]){
      stackss s=new stackss();
      s.push(10);
      s.push(20);
      s.push(30);
      s.push(40);
      s.show();
    }
  }
