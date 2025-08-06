package Queue;

public class QueueUsingArrays {
    private int[] queue;
    private int size;
    private int rear;
    private int front;
    private int capacity;
    public ArrayQueue(int capacity){
        this.capacity=capacity;
        front=0;
        rear=-1;
        size=0;
    }
    public void enqueue(int value){
        if(isFull()){
        System.out.println("full"+value);
        }
        else{
            rear=(rear+1)%capacity;

        }
    }
    public int dequeue(){

    }
    public 
}
