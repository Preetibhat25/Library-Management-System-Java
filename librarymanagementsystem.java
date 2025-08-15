import java.util.*;
class book{
    int bid; //book id
    String btitle; //book title
    String bauthor; // book author
    boolean accessible ; //availability of book
    book(int id, String title, String author ){
        this.bid = id;
        this.btitle = title;
        this.bauthor = author;
        this.accessible = true;


    }
    @Override
    public String toString(){
        return "[ID " + bid + "]" + "Title : " + btitle + "Author : " + bauthor + "=" + (accessible ? "Yes" : "Issued");
    }

}

class librarymanagementsystem {
    static ArrayList<book > lib = new ArrayList<>();
    static Scanner s = new Scanner(System.in);
    /**
     * @param args
     */
    public static void main(String[] args) {
        System.out.println("---- WELCOME----");
        boolean management = true;
        while(management){
            System.out.println("\n Choose one from below");
            System.out.println("1. Display all books");
            System.out.println("2. Submit book");
            System.out.println("3. Check out a book");
            System.out.println("4. Check in a book");
            System.out.println("5. Exit");

            System.out.print("Enter a choice");
            int ch = s.nextInt();
            switch(ch){
                case 1 -> disbook();
                case 2 -> addbook();
                case 3 -> borrowbook();
                case 4 -> returnbook();
                case 5 ->{
                    System.out.println("Bye");
                    management = false;


                }
                default -> System.out.println("Invalid choice");
            }
        }
    }
    static void disbook(){
        if(lib.isEmpty()){
            System.out.println("No book available");
        }
        else{
            for(book b : lib){
                System.out.println(b);
            }
        }
    }
    static void addbook(){
        System.out.print("Enter Book ID: ");
        int id = s.nextInt();
        s.nextLine();
        System.out.print("Enter Book Title: ");
        String title = s.nextLine();
        System.out.print("Enter Author Name: ");
        String author = s.nextLine();

        lib.add(new book(id, title, author));
        System.out.println("Book added successfully.");
    }
    static void borrowbook() {
        System.out.print("Enter Book ID to borrow: ");
        int id = s.nextInt();
        for (book b : lib) {
            if (b.bid == id && b.accessible) {
                b.accessible = false;
                System.out.println("Book borrowed successfully.");
                return;
            }
        }
        System.out.println("Book not available or invalid ID.");
    }

static void returnbook() {
        System.out.print("Enter Book ID to return: ");
        int id = s.nextInt();
        for (book b : lib) {
            if (b.bid == id && !b.accessible) {
                b.accessible = true;
                System.out.println("Book returned successfully.");
                return;
            }
        }
        System.out.println("Invalid Book ID or the book was not borrowed.");
    }
    
}
