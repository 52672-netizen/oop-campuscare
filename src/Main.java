import person.*;
import ticket.*;
import java.util.*;

public class Main {
    static ArrayList<Person> persons = new ArrayList<>();
    static ArrayList<Ticket> tickets = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("CampusCare App Started");
        while(true) {
            System.out.println("\n1.Add Person\n2.Create Ticket\n3.View Tickets\n4.Update Status\n5.Exit");
            int choice = sc.nextInt();

            switch(choice) {

                case 1:
                    System.out.println("1.Student 2.Staff");
                    int type = sc.nextInt();
                    System.out.print("ID Name Email: ");
                    int id = sc.nextInt();
                    String name = sc.next();
                    String email = sc.next();

                    if(type==1) {
                        System.out.print("Program Semester: ");
                        String prog = sc.next();
                        int sem = sc.nextInt();
                        persons.add(new Student(id,name,email,prog,sem));
                    } else {
                        System.out.print("Department: ");
                        String dep = sc.next();
                        persons.add(new Staff(id,name,email,dep));
                    }
                    break;

                case 2:
                    System.out.println("1.Maintenance 2.Cleaning");
                    int t = sc.nextInt();
                    System.out.print("ID Title Desc Location: ");
                    int tid = sc.nextInt();
                    String title = sc.next();
                    String desc = sc.next();
                    String loc = sc.next();

                    if(t==1)
                        tickets.add(new MaintenanceTicket(tid,title,desc,loc));
                    else
                        tickets.add(new CleaningTicket(tid,title,desc,loc));
                    break;

                case 3:
                    for(Ticket tk : tickets)
                        tk.print();
                    break;

                case 4:
                    System.out.print("Enter Ticket ID: ");
                    int search = sc.nextInt();

                    for(Ticket tk : tickets) {
                        if(tk.getId()==search) {
                            System.out.print("New Status: ");
                            String st = sc.next();
                            tk.setStatus(st);
                        }
                    }
                    break;

                case 5:
                    return;
            }
        }
    }
}
