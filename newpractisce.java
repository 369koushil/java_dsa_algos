import java.io.*; // For BufferedReader and InputStreamReader
import jade.core.*; // For Agent, AID
import jade.core.behaviours.*; // For SimpleBehaviour
import jade.lang.acl.*; // For ACLMessage

public class AgentSender extends Agent {

    protected void setup() {
        // Add a SimpleBehaviour to this agent
        addBehaviour(new SimpleBehaviour(this) {
            private boolean finished = false;

            public void action() {
                try {
                    System.out.println("\nEnter responder agent name: ");
                    BufferedReader buff = new BufferedReader(new InputStreamReader(System.in));
                    String responder = buff.readLine();

                    // Create an ACLMessage with INFORM performative
                    ACLMessage msg = new ACLMessage(ACLMessage.INFORM);
                    // Add the receiver using its AID (Agent Identifier)
                    msg.addReceiver(new AID(responder));
                    msg.setContent("FirstInform");
                    // Send the message
                    send(msg);
                    System.out.println("\nFirst INFORM sent");

                    doWait(5000); // Wait for 5 seconds

                    msg.setLanguage("PlainText");
                    msg.setContent("SecondInform");
                    send(msg);
                    System.out.println("\nSecond INFORM sent");

                    doWait(5000); // Wait for 5 seconds

                    msg.setContent("\nThirdInform"); // Reusing the same message object
                    send(msg);
                    System.out.println("\nThird INFORM sent");

                    doWait(1000); // Wait for 1 second

                    msg.setOntology("ReceiveTest");
                    msg.setContent("FourthInform");
                    send(msg);
                    System.out.println("\nFourth INFORM sent");

                    finished = true; // Mark the behaviour as finished
                    myAgent.doDelete(); // Agent self-destructs
                } catch (IOException ioe) {
                    ioe.printStackTrace();
                }
            }

            public boolean done() {
                // This behaviour finishes when 'finished' is true
                return finished;
            }
        });
    }
}