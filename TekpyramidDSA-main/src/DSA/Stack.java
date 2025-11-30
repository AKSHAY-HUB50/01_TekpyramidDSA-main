package DSA;

import java.util.Arrays;

public class Stack {

    int [] stack;
    int topOfStack;

    public Stack(int size)
    {
        stack =  new int[size];
        topOfStack = -1;
    }
    public boolean isEmpty()
    {
        return topOfStack == -1;
    }
    public boolean isFull()
    {
        return  topOfStack == stack.length-1;
    }
    public void push(int no)
    {
        if(isFull()){
        System.out.println("Stack is Allready Full");
    }else {
            stack[++topOfStack] = no;
            System.out.println("The value " + no + "Is Inserted");
        }
    }


    public void pop()
    {
        if (isEmpty()){
            System.out.println("Stack is Already Empty");
        }else{
            int value = stack[topOfStack];

            topOfStack--;
            System.out.println(value + " " + "Is removed");
        }
    }
    public void peek(){
        if(isEmpty()){
            System.out.println("Stack is Empty..");
        }else{
            System.out.println("Peek value is:"+stack[topOfStack]);
        }
    }
    public void delete(){
        stack = null;
        System.out.println("Stack is Deleted..");
    }

    public static void main(String[] args) {
        Stack p1 =  new Stack(5);

        p1.push(10);
        p1.push(20);
        p1.push(30);
        p1.push(40);
        p1.push(50);

        p1.pop();
        p1.pop();







    }
}
