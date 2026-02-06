/**
 * class QueueTester
 *
 * @author Jim
 * @version 1.0
 */
public class QueueTester {
    private Queue queue;
    
    public QueueTester(){
        queue = new Queue();
    }
    
    public QueueTester(Queue queue){
        this.queue = queue;
    }
    
    /**
     * add item to queue
     */
    public void addString(String str) {
        queue.add(str);   // attempt to push
        System.out.println("Added new string");
    }
    
    /**
     * remove item from queue
     */
    public void removeString() {
        String result = (String) queue.remove();
        if (result!=null)
            System.out.println("String is :" + result);
        else
            System.out.println("Remove was unsuccessful");
    }
    
    /**
     * check if queue is empty
     */
    public void checkIfEmpty() {
        if (queue.isEmpty())
            System.out.println("Queue empty");
        else
            System.out.println("SQueue is not empty");
    }
    
 
    
    /**
     * list the strings in queue
     */
    public void listStringsInQueue() {
        if (queue.isEmpty()) {
            System.out.println("Queue empty");
        }
        else {
            System.out.println("Strings in stack are: ");
            System.out.println();
            Node node = queue.head;
            while (node != null){
                String item = (String)node.dataItem;
                System.out.println(item);
                node = node.nextNode;
            }
            System.out.println();
        }
    }
    
}  
