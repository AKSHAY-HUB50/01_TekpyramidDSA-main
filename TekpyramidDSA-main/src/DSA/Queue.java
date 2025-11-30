package DSA;

public class Queue {

    int [] queue;
    int topOpQueue;
    int beginingOfQueue;


    public Queue(int size){
        queue = new int[size];
        topOpQueue=beginingOfQueue=-1;

    }
    public boolean isFull(){
        return topOpQueue == queue.length-1;
    }
    public boolean isEmpty(){

        return topOpQueue == -1 || beginingOfQueue == queue.length;
    }
    public void enqueue(int no){

        if(isFull()){
            System.out.println("Queue is Full");
        }else if(beginingOfQueue==-1){
            beginingOfQueue = 0;
            queue[++topOpQueue] = no;
            System.out.println("---------------Inserted-------------------");
            System.out.println(no);

        }else{
            queue[++topOpQueue] =no;
            System.out.println("-----Inserted-----");
            System.out.println(no);
        }
    }
    public void deque(){
        if(isEmpty()){
            System.out.println("queue is Empty..");
        }else{
            int value = queue[beginingOfQueue];
            beginingOfQueue++;
            if(beginingOfQueue > topOpQueue){
                beginingOfQueue=topOpQueue=-1;
            }
            System.out.println("-----Removed---------");
            System.out.println(value);
        }
    }
    public void peek(){
        if(isEmpty()){
            System.out.println("Queue Is Empty");
        }else{
            System.out.println("Peek Element Is -->"+  queue[beginingOfQueue]);
        }
    }
    public void delete(){
        queue = null;
        System.out.println("The Queue is Deleted ");
    }

    public static void main(String[] args) {
        Queue q1 = new Queue(5);

        q1.enqueue(10);
        q1.enqueue(20);
        q1.enqueue(30);
        q1.enqueue(40);
        q1.enqueue(50);

        q1.enqueue(40);


    }
}
