/**
 * class MessageReceiver
 * 
 * @author Jim
 * @version 1.0
 */
public class MessageReceiver
{

    /**
     * receiveMessage - receives and outputs a message from a specified queue
     * 
     * @param Queue  the message queue
     */
    public void receiveMessage(Queue q)
    {
        Message m = (Message) q.remove();
        if (m != null)
        {
            System.out.println("Date: " + m.getDate());
            System.out.println("From: " + m.sender);
            System.out.println("To: " + m.recipient);
            System.out.println("Content: " + m.content);
        }
        else
            System.out.println("No messages to receive");
    }
    
    
    /**
     * showQueue - receives and outputs a message from a specified queue
     * 
     * @param Queue  the message queue
     */
    public void showQueue(Queue q)
    {
        Message m;
        
        System.out.println("Queue contains " + q.size() + " messages");
        
        if (q.isEmpty()) {
            System.out.println("Queue empty");
        }
        else {
            Node node = q.head;
            while (node != null){
                m = (Message)node.dataItem;
                System.out.println(m.getDate() + ", From:" + m.sender + ", To:" + m.recipient);
                node = node.nextNode;
            }
        }      
    }
}