import java.util.*;
class mystack{
    Stack <Integer> s;
    Stack <Integer> a;
    mystack(){
        s=new Stack<Integer>();
        a=new Stack<Integer>();
    }
    void getmin(){
        if(a.isEmpty())
           System.out.println("min stack is empty");
           else
           System.out.println("minimum element is"+a.peek());
    }
    void peek(){
        if(s.isEmpty()){
            System.out.println("stack is empty");
            return;
        }
        int t=s.peek();
        System.out.println("top most element is:"+t);
    }
    void pop(){
        if(s.isEmpty()){
            System.out.println("stack is empty");
            return;
        }
        int t=s.pop();
        System.out.println("removed element:"+t);
        if(!a.isEmpty() && t==a.peek())
        a.pop();
    }
    void push(int x){
        if(s.isEmpty()){
            s.push(x);
            a.push(x);
            System.out.println("number is inserted:"+x);
            return;
        }else{
            s.push(x);
            System.out.println("number is inserted:"+x);
        }
        if(x<=a.peek())
        a.push(x);
    }
}
public class minstack{
    public static void main(String[]args){
        mystack s=new mystack();
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            int m=sc.nextInt();
            s.push(m);
        }
        s.getmin();
        s.pop();
        s.getmin();
        s.pop();
        s.peek();
    }
}
