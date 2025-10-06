/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nepomucenoqueuearray;

/**
 *
 * @author User
 */
public class QueueArray {

    Employee[] employees;
    int front;
    int rear;

    public QueueArray(Employee[] employee, int front, int rear) {
        this.employees = employee;
        this.front = front;
        this.rear = rear;
    }

    public void enqueue(Employee employee) {
        if (isFull()) {
            employees[rear++] = employee;
        } else {
            System.out.println("Queue is Full");
        }

    }

    public void dequeue() {
        if (isEmpty()) {
        }
        Employee Employees = employees[front];
        employees[front] = null;

    }

    public Employee peek() {
        return employees[front];
    }

    private boolean isFull() {
        System.out.println(" is full");
        return false;

    }

    private boolean isEmpty() {
        System.out.println("is Empty");
        return false;

    }
    public void display(){
        if (isEmpty()) {
            System.out.println("queue is empty");
         return;
        }
        System.out.println(" Employee: ");
        for (int i = 0; 1 < 10; i++) {
        }
    }
        
}
