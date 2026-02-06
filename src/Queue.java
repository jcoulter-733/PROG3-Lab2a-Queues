/**
 * class Queue 
 * 
 * @author Jim
 * @version 1.0
 */
public class Queue
{
    public Node head;
    public Node tail;

    /**
     * Constructor for objects of class LinkedQueue
     */
    public Queue()
    {
        // initialise head and tail references
        head = null;
        tail = null;
    }

    

    /**
     * Method destroy - sets all queue entries to null
     * 
     **/
    public void destroy()
    {
        Node temp = new Node();
        Node setNull = new Node();
        temp = head;
        while (temp!=null)
        {
            setNull = temp;
            temp = temp.nextNode;
            setNull = null;
        }
        head = null;
        tail = null;
    }

    /**
     * Method isEmpty
     * 
     * @return     true if queue is empty 
     **/
    public boolean isEmpty()
    {
        return head == null;
    } 
    
    /**
     * Method isFull. Not properly implemented here
     * @return      true if full
     */
     public boolean isFull( )
     {
         return false; 
     }

    /**
     * Method add
     * 
     * @param        o
     **/
    public void add(Object o)
    {
        Node newNode = new Node();
        newNode.dataItem = o;
        if (tail == null) 
        {
            head = newNode;
            tail = newNode;
        }
        else
        {
            tail.nextNode = newNode;
            tail = newNode;
        }
    }
    
     /**
     * Method remove
     * 
     * @return     Object - dataItem at head of queue
     **/
    public Object remove()
    {
       if (head == null) 
            return null;
       else
       {
            Node temp = new Node();
            temp = head;
            head = head.nextNode;
            if (head == null) tail = null;
            return temp.dataItem;
       }
    }
  
    /**
     * Method size
     * 
     * @return     number of entries in queue
     **/
    public int size()
    {
        int count = 0;
        for (Node current=head;current!=null;current=current.nextNode)
            count++;
        return count;
    }


}
