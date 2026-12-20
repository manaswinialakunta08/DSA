import java.util.Scanner;

class Stack{
    int arr[];
    int size;
    int top;


// constructor to initialize the values
Stack(int size) 
{
    this.size = size;
    arr = new int[size];
    top = -1;
}

// push operation
void push(int value)
{
    if(size == -1)
    {
        System.out.println("Stack overflow");
    }
    else
    {
        top++;
        arr[top]=value;
        System.out.println("value inseted!");
    }
}

// pop operation

void pop()
{
    if (top == -1 )
    {
        System.out.println("stack is empty!");
    }
    else{
        System.out.println("arr[top] is the deleted item");
        top--;
    }
}

// peek operation(to return the top most element)

void peek()
{
    if(top == -1)
    {
        System.out.println("stack is empty ");
    }
    else{
        System.out.println(arr[top]);
    }
}

// to check stack is empty

void Isempty()
{
    if(top == -1)
    {
        System.out.println("stack is empty");

    }
    else{
        System.out.println("stack is not empty");
    }
}

// to check stack is full

void IsFull()
{
    if (top == size-1)
    {
        System.out.println("stack is full ");
    }
    else{
        System.out.println("stack is not full");
    }
}

// to display the elements

void display()
{
    if(top == -1)
    {
        System.out.println("stack is empty");
    }
    else{
        for(int i = top ; i >= 0 ; i--)
        {
            System.out.println(arr[i]);
        }
    }
}
}

public class Main{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the stack size");
        int size = sc.nextInt();

        Stack s = new Stack(size);
       

        int choice = 0 ;

        while(choice != 7)
        {
            System.out.println("\n1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Peek");
            System.out.println("4. Is Empty");
            System.out.println("5. Is Full");
            System.out.println("6. Display");
            System.out.println("7. Exit");


            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            if (choice == 1)
            {
                System.out.println("enter the value");
                int value = sc.nextInt();
                s.push(value);

            }

            else if(choice == 2 )
            {
                s.pop();
            }

             else if(choice == 3 )
            {
                s.peek();
            }

             else if(choice == 4 )
            {
                s.Isempty();
            }

             else if(choice == 5 )
            {
                s.IsFull();
            }

             else  if(choice == 6 )
            {
                s.display();
            }
            else  if(choice == 7)
            {
                System.out.println("program existed");
            }

             else {
                System.out.println("Invalid choice");
            }

        }
        sc.close();
    }
  
}
