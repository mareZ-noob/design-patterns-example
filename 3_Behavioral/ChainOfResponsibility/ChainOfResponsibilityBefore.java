public class ChainOfResponsibilityBefore {
    public static void main(String[] args) {
        SupportSystem system = new SupportSystem();
        
        System.out.println("-----Ticket 1-----");
        SupportTicket ticket1 = new SupportTicket("Password reset", 1);
        system.handleTicket(ticket1);
        
        System.out.println("-----Ticket 2-----");
        SupportTicket ticket2 = new SupportTicket("Database connection error", 3);
        system.handleTicket(ticket2);
        
        System.out.println("-----Ticket 3-----");
        SupportTicket ticket3 = new SupportTicket("System crash", 4);
        system.handleTicket(ticket3);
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

class SupportSystem {
    public void handleTicket(SupportTicket ticket) {
        // Logic phức tạp với nhiều if-else
        if (ticket.getPriority() == 1) {
            // Junior support xử lý
            System.out.println("Junior Support handling: " + ticket.getIssue());
            System.out.println("Response: Basic troubleshooting provided");
        } else if (ticket.getPriority() == 2) {
            // Senior support xử lý
            System.out.println("Senior Support handling: " + ticket.getIssue());
            System.out.println("Response: Advanced solution provided");
        } else if (ticket.getPriority() == 3) {
            // Team Lead xử lý
            System.out.println("Team Lead handling: " + ticket.getIssue());
            System.out.println("Response: Escalated to engineering team");
        } else if (ticket.getPriority() == 4) {
            // Manager xử lý
            System.out.println("Manager handling: " + ticket.getIssue());
            System.out.println("Response: Emergency protocol activated");
        } else {
            System.out.println("Invalid priority level!");
        }
        
        // Vi phạm Open/Closed: thêm level mới phải sửa code này
        // Khó test từng handler riêng biệt
    }
}
