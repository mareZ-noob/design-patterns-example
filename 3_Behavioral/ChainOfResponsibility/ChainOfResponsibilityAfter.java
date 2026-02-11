public class ChainOfResponsibilityAfter {
    public static void main(String[] args) {
        SupportHandler junior = new JuniorSupport();
        SupportHandler senior = new SeniorSupport();
        SupportHandler lead = new TeamLead();
        SupportHandler manager = new Manager();
        
        // junior -> senior -> lead -> manager
        junior.setNext(senior);
        senior.setNext(lead);
        lead.setNext(manager);
        
        System.out.println("-----Ticket 1-----");
        SupportTicket ticket1 = new SupportTicket("Password reset", 1);
        junior.handleTicket(ticket1);
        
        System.out.println("-----Ticket 2-----");
        SupportTicket ticket2 = new SupportTicket("Database connection error", 3);
        junior.handleTicket(ticket2);
        
        System.out.println("-----Ticket 3-----");
        SupportTicket ticket3 = new SupportTicket("System crash", 4);
        junior.handleTicket(ticket3);

        System.out.println("-----Ticket 4-----");
        SupportTicket ticket4 = new SupportTicket("Solution Design", 2);
        junior.handleTicket(ticket4);
        
        // Dễ dàng thêm/xóa handler trong chain
        // Mỗi handler độc lập, dễ test
    }
}

class SupportTicket {
    private String issue;
    private int priority; // 1: Low, 2: Medium, 3: High, 4: Critical
    
    public SupportTicket(String issue, int priority) {
        this.issue = issue;
        this.priority = priority;
    }
    
    public String getIssue() { 
        return issue; 
    }
    public int getPriority() { 
        return priority; 
    }
}

// Handler interface
abstract class SupportHandler {
    protected SupportHandler nextHandler;
    
    public void setNext(SupportHandler handler) {
        this.nextHandler = handler;
    }
    
    public abstract void handleTicket(SupportTicket ticket);
}

// Concrete Handlers
class JuniorSupport extends SupportHandler {
    @Override
    public void handleTicket(SupportTicket ticket) {
        if (ticket.getPriority() == 1) {
            System.out.println("Junior Support handling: " + ticket.getIssue());
            System.out.println("Response: Basic troubleshooting provided");
        } else if (nextHandler != null) {
            nextHandler.handleTicket(ticket);
        }
    }
}

class SeniorSupport extends SupportHandler {
    @Override
    public void handleTicket(SupportTicket ticket) {
        if (ticket.getPriority() == 2) {
            System.out.println("Senior Support handling: " + ticket.getIssue());
            System.out.println("Response: Advanced solution provided");
        } else if (nextHandler != null) {
            nextHandler.handleTicket(ticket);
        }
    }
}

class TeamLead extends SupportHandler {
    @Override
    public void handleTicket(SupportTicket ticket) {
        if (ticket.getPriority() == 3) {
            System.out.println("Team Lead handling: " + ticket.getIssue());
            System.out.println("Response: Escalated to engineering team");
        } else if (nextHandler != null) {
            nextHandler.handleTicket(ticket);
        }
    }
}

class Manager extends SupportHandler {
    @Override
    public void handleTicket(SupportTicket ticket) {
        if (ticket.getPriority() == 4) {
            System.out.println("Manager handling: " + ticket.getIssue());
            System.out.println("Response: Emergency protocol activated");
        } else {
            System.out.println("No handler available for this ticket");
        }
    }
}
