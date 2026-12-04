
package user;

public class Linkedlist {

    Node head;
    Node tail;

    public Linkedlist() {
        this.head = null;
        this.tail = null;
    }

    public void adduser(User data) {

        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
    }

    public void searchuser(int user_id) {

        Node current = head;

        while (current != null) {

            if (current.data.getUserId() == user_id) {

                System.out.println("User found!");
                System.out.println("User ID: " + current.data.getUserId());
                System.out.println("Name: " + current.data.getUserName());
                System.out.println("Phone: " + current.data.getPhoneNumber());
                System.out.println("CNIC: " + current.data.getCNIC());

                return;
            }

            current = current.next;
        }

        System.out.println("User not found!");
    }

    public void displayuser() {

        if (head == null) {
            System.out.println("No users available!");
            return;
        }

        Node current = head;

        while (current != null) {

            System.out.println("User ID: " + current.data.getUserId());
            System.out.println("Name: " + current.data.getUserName());
            System.out.println("Phone: " + current.data.getPhoneNumber());
            System.out.println("CNIC: " + current.data.getCNIC());

            System.out.println("--------------------");

            current = current.next;
        }
    }

    public void updateuser(User u) {

        Node current = head;

        while (current != null) {

            if (current.data.getUserId() == u.getUserId()) {

                current.data.setUserName(u.getUserName());
                current.data.setPhoneNumber(u.getPhoneNumber());
                current.data.setCNIC(u.getCNIC());

                System.out.println("User updated in Linked List!");
                return;
            }

            current = current.next;
        }

        System.out.println("User not found!");
    }

    public void deleteuser(int user_id) {

        if (head == null) {
            System.out.println("User not found!");
            return;
        }

        if (head.data.getUserId() == user_id) {

            head = head.next;

            if (head == null) {
                tail = null;
            }

            System.out.println("User deleted from Linked List!");
            return;
        }

        Node current = head;

        while (current.next != null) {

            if (current.next.data.getUserId() == user_id) {

                if (current.next == tail) {
                    tail = current;
                }

                current.next = current.next.next;

                System.out.println("User deleted from Linked List!");
                return;
            }

            current = current.next;
        }

        System.out.println("User not found!");
    }
}
