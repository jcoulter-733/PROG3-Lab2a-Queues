/**
 * class MessageSender
 * 
 * @author Jim
 * @version 1.0
 */
public class MessageSender
{

    /**
     * sendMessage - places a message on a specified queue
     * 
     * @param  sender - the sender
     * @param  recipient - the recipient
     * @param  content - the message content
     * @param q - the message queue
     */
    public void sendMessage(String sender, String recipient, String content, Queue q)
    {
        Message m = new Message(sender, recipient, content);
        if(!q.isFull()){
            q.add(m);
            System.out.println("Message placed on queue");
        }
        else
            System.out.println("Cannot send - queue is full");
    }
}