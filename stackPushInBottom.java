import java.util.*;
public class stackPushInBottom {
    public static void pushAtBottom(int data, Stack<Integer> list){
        if(list.isEmpty()){
            list.push(data);
            return;
        }
        int top=list.pop();
        pushAtBottom(data, list);
        list.push(top);
    }
    public static void main(String[] args) {
        Stack<Integer> list = new Stack<>();

        list.push(1);
        list.push(2);
        list.push(3);

        pushAtBottom(4,list);

        while(!list.isEmpty()){
            System.out.println(list.peek());
            list.pop();
        }
    }
    
}
