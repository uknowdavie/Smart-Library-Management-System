
public class SmartLibraryManagementSystem {
    static class Book {
        int bookId;
        String title;
        String author;
        double price;
        Book(int bookId, String title, String author, double price) {
            this.bookId = bookId;
            this.title = title;
            this.author = author;
            this.price = price;
        }
        public String toString() {
            return "[" + bookId + "] " + title + " (Rs. " + price + ")";
        }
    }
    static class BookNode {
        Book data;
        BookNode next;
        BookNode(Book data) {
            this.data = data;
            this.next = null;
        }
    }
    static class HistoryNode {
        Book data;
        HistoryNode prev, next;
        HistoryNode(Book data) {
            this.data = data;
        }
    }
    public static BookNode removeDuplicates(BookNode head) {
        BookNode current = head;
        while (current != null && current.next != null) {
            if (current.data.bookId == current.next.data.bookId) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }
        return head;
    }
    public static int searchByTitleRecursive(BookNode head, String query) {
        if (head == null) {
            return 0;
        }
        int count = 0;
        if (head.data.title.toLowerCase().contains(query.toLowerCase())) {
            System.out.println("Found: " + head.data);
            count = 1;
        }
        return count + searchByTitleRecursive(head.next, query);
    }
    static class ReadingHistory {
        HistoryNode head, tail;
        void addHistory(Book book) {
            HistoryNode newNode = new HistoryNode(book);
            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }
        boolean removeHistory(int bookId) {
            HistoryNode current = head;
            while (current != null) {
                if (current.data.bookId == bookId) {
                    if (current == head) {
                        head = current.next;
                    } else {
                        current.prev.next = current.next;
                    }
                    if (current == tail) {
                        tail = current.prev;
                    } else {
                        current.next.prev = current.prev;
                    }
                    return true;
                }
                current = current.next;
            }
            return false;
        }
        void displayForward() {
            HistoryNode current = head;
            System.out.print("History (Forward): ");
            while (current != null) {
                System.out.print(current.data);
                if (current.next != null) {
                    System.out.print(" <-> ");
                }
                current = current.next;
            }
            System.out.println();
        }
        void displayBackward() {
            HistoryNode current = tail;
            System.out.print("History (Backward): ");
            while (current != null) {
                System.out.print(current.data);
                if (current.prev != null) {
                    System.out.print(" <-> ");
                }
                current = current.prev;
            }
            System.out.println();
        }
    }
    static class ReturnStack {
        BookNode top;
        void returnBook(Book book) {
            BookNode newNode = new BookNode(book);
            newNode.next = top;
            top = newNode;
        }
        Book processReturn() {
            if (top == null) {
                System.out.println("Drop-box is empty");
                return null;
            }
            Book book = top.data;
            top = top.next;
            return book;
        }
        Book peekTopReturn() {
            if (top == null) {
                return null;
            }
            return top.data;
        }
    }
        static class ReservationQueue {
        static class StudentNode {
            String studentName;
            StudentNode next;
            StudentNode(String studentName) {
                this.studentName = studentName;
            }
        }
        StudentNode front, rear;
        void joinWaitlist(String studentName) {
            StudentNode newNode = new StudentNode(studentName);
            if (rear == null) {
                front = rear = newNode;
            } else {
                rear.next = newNode;
                rear = newNode;
            }
        }
        String allocateBook() {
            if (front == null) {
                return null;
            }
            String name = front.studentName;
            front = front.next;
            if (front == null) {
                rear = null;
            }
            return name;
        }
        void displayWaitlist() {
            StudentNode current = front;
            System.out.print("Current Waitlist: ");
            if (current == null) {
                System.out.println("Empty");
                return;
            }
            while (current != null) {
                System.out.print(current.studentName);
                if (current.next != null) {
                    System.out.print(" -> ");
                }
                current = current.next;
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Book b1 = new Book(101, "Data Structures", "Mark", 400.0);
        Book b2 = new Book(101, "Data Structures", "Mark", 400.0);
        Book b3 = new Book(102, "Java Basics", "James", 300.0);
        Book b4 = new Book(103, "Python Guide", "Guido", 600.0);
        Book b5 = new Book(104, "Database Systems", "Raghu", 500.0);
        Book b6 = new Book(105, "Computer Networks", "Andrew", 700.0);
        BookNode head = new BookNode(b1);
        head.next = new BookNode(b2);
        head.next.next = new BookNode(b3);
        head.next.next.next = new BookNode(b4);
        head.next.next.next.next = new BookNode(b5);
        head.next.next.next.next.next = new BookNode(b6);
        System.out.println("TASK 1: REMOVE DUPLICATES");
        head = removeDuplicates(head);
        BookNode current = head;
        System.out.print("Unique Catalog: ");
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println(" -> null\n");
        System.out.println("TASK 2: RECURSIVE TITLE SEARCH");
        System.out.println("Recursive Search Results for 'data':");
        int matches = searchByTitleRecursive(head, "data");
        System.out.println("Total Matches Found: " + matches + "\n");
        System.out.println("TASK 3: BROWSING HISTORY");
        ReadingHistory history = new ReadingHistory();
        history.addHistory(b1);
        history.addHistory(b3);
        history.addHistory(b5);
        history.removeHistory(102);
        history.displayForward();
        history.displayBackward();
        System.out.println();
        System.out.println("TASK 4: BOOK RETURN DROP-BOX");
        ReturnStack stack = new ReturnStack();
        stack.returnBook(b1);
        stack.returnBook(b4);
        stack.returnBook(b6);
        System.out.println("Top of Drop-Box: " + stack.peekTopReturn());
        System.out.println("Processed Return: " + stack.processReturn());
        System.out.println("Next Top of Drop-Box: " + stack.peekTopReturn());
        System.out.println();
        System.out.println("TASK 5: STUDENT RESERVATION WAITLIST");
        ReservationQueue queue = new ReservationQueue();
        queue.joinWaitlist("Aarav");
        queue.joinWaitlist("Priya");
        queue.joinWaitlist("Rohan");
        System.out.println("Allocated book to: " + queue.allocateBook());
        queue.displayWaitlist();
    }
}
