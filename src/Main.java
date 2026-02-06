public class Main {
    public static void main(String[] args) {
        QueueTester queueTester = new QueueTester();

        MessageSender sender = new MessageSender();
        MessageReceiver receiver = new MessageReceiver();
        Queue q = new Queue();

        // Add messages to the queue
        sender.sendMessage("Bob","Alice","Hello",q);
        sender.sendMessage("Jane","Joe","Good Morning",q);
        sender.sendMessage("Jack","Jill","See you later",q);

        receiver.showQueue(q); // Show the Queue
        receiver.receiveMessage(q); // Receive a message (Remove from queue)
        receiver.showQueue(q); // Show the queue again

        sender.sendMessage("Romeo", "Juliet", "Hi", q);
        receiver.showQueue(q);


//        queueTester.checkIfEmpty();
//        queueTester.addString("A");
//        queueTester.listStringsInQueue();
//        queueTester.addString("D");
//        queueTester.listStringsInQueue();
//        queueTester.addString("Z");
//        queueTester.listStringsInQueue();
//        queueTester.removeString();
//        queueTester.listStringsInQueue();
//        queueTester.addString("X");
//        queueTester.listStringsInQueue();
//        queueTester.addString("C");
//        queueTester.listStringsInQueue();
//        queueTester.removeString();
//        queueTester.listStringsInQueue();
//        queueTester.addString("F");
//        queueTester.listStringsInQueue();
//        queueTester.removeString();
//        queueTester.listStringsInQueue();

    }
}
