class Node 
{
    int rollno;
    String name;
    int marks;
    Node next;

    Node(int rollno,String name,int marks) 
    {
        this.rollno = rollno;
        this.name = name;
        this.marks = marks;
        this.next = null;
    }
}

class LinkedList 
{
    Node head;
    
    public void insert(int rollno,String name,int marks) 
    {
        Node newNode = new Node(rollno,name,marks);

        if (head == null) 
        {
            head = newNode;
            return;
        }
        Node temp = head;

        while (temp.next != null) 
        {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    public void show() 
    {
        Node temp = head;
        while (temp != null) 
        {
            System.out.println("Roll No: " + temp.rollno +
                               ", Name: " + temp.name +
                               ", Marks: " + temp.marks);
            temp = temp.next;
        }
        System.out.println("Null");
    }
}

class Sample {
    public static void main(String[] args) 
    {
        LinkedList l1 = new LinkedList();
        l1.insert(1,"om",100);
        l1.insert(2,"parth",98);
        l1.insert(3,"ram",99);
        l1.show(); 
    }
}
