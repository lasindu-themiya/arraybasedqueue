package com.example;

public class Main {
    public static void main(String[] args) {
        // StaticQueue queue = new StaticQueue(4);
        // queue.enqueue(10);
        // queue.enqueue(20);
        // queue.enqueue(30);
        // queue.display();
        // queue.dequeue();
        // queue.display();
        // queue.enqueue(10);
        // queue.enqueue(20);
        // queue.enqueue(30);
        // queue.display();

        StaticQueueNew queue = new StaticQueueNew(4);
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.display();
        queue.dequeue();
        queue.display();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.display();
    }
}