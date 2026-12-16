package exceptions;

public class LibraryDemo {

    int bookid;
    String title;
    String author;
    int avcop;

    public LibraryDemo(int bookid, String title, String author, int avcop) {
        this.author = author;
        this.avcop = avcop;
        this.bookid = bookid;
        this.title = title;
    }

    public static void main(String[] args) {
        library l = new library();
        try {
            l.addBook(new LibraryDemo(201, "Java Basics", "James", 1));
            l.addBook(new LibraryDemo(201, "Java Basics", "James", 1));
            l.addBook(new LibraryDemo(202, "Data Structures", "Mark", 3));
            l.issuebook(201);
            l.issuebook(201); // no copies left
        } catch (Exception e) {
            System.out.println("\nError: " + e.getMessage());
        }
        l.display();
    }

    static class library {

        LibraryDemo item[] = new LibraryDemo[5];
        int count;

        public void addBook(LibraryDemo b) throws InvalidBookException {
            if (b.avcop < 0) {
                throw new InvalidBookException("no negitive copieds ");
            }
            for (int i = 0; i < count; i++) {
                if (b.bookid == item[i].bookid) {
                    throw new InvalidBookException("no dupliate copieds ");
                }
            }
            if (count == item.length) {
                throw new InvalidBookException(" libraby is full");
            }

            item[count] = b;
            count++;
            System.out.println("Book Added Successfully!");
        }

        public void issuebook(int bookid) throws BookNotFoundException, BookNotAvailableException {
            for (int i = 0; i < count; i++) {
                if (item[i].bookid == bookid) {
                    if (item[i].avcop == 0) {
                        throw new BookNotAvailableException("that books  is present not availavle");
                    }
                    item[i].avcop--;
                    System.out.println("\nBook Issued Successfully!");
                    System.out.println("Remaining Copies: " + item[i].avcop);
                    return;
                }
            }
            throw new BookNotFoundException("book is notfound");
        }

        public void returnbook(int bookid) throws BookNotFoundException {
            for (int i = 0; i < count; i++) {
                if (item[i].bookid == bookid) {
                    item[i].avcop++;
                    System.out.println("\nBook Returned Successfully!");
                    System.out.println("Available Copies: " + item[i].avcop);
                    return;
                }

                throw new BookNotFoundException("book not found");
            }
        }

        public void display() {
            System.out.println("full libraby");
            for (int i = 0; i < count; i++) {
                System.out.println(
                    "int bookid;" +
                        item[i].bookid +
                        " \r\n" +
                        "	String title;" +
                        item[i].title +
                        "\r\n" +
                        "	String author;" +
                        item[i].author +
                        "\r\n" +
                        "	int avcop;" +
                        item[i].avcop
                );
            }
        }
    }
}
