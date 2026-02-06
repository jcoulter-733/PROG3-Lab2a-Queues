import java.text.*;
import java.util.Date;

/**
 * class Message
 * 
 * @author Jim 
 * @version 1.0
 */
public class Message
{
    public String sender;
    public String recipient;
    public String content;
    public Date date;

    /**
     * Constructors for objects of class Message
     */
    public Message()
    {
        this.sender = "unknown sender";
        this.recipient = "unknown recipient";
        this.content = "none";
        this.date = new Date();
    }

     public Message(String sender, String recipient, String content)
    {
        this.sender = sender;
        this.recipient = recipient;
        this.content = content;
        this.date = new Date();
    }

   /**
    * returns date/time at which message was created
    * 
    * @return     String - formatted representation of date field
    **/
    public String getDate()
    {
        return DateFormat.getDateTimeInstance().format(this.date);
    }

}