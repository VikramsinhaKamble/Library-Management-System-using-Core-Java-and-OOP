import java.util.Scanner;

public class Book 
{
    String title;
    String author;
    String isbn;
    boolean isBorrowed = false;

    static int totalBooks = 5;

    Book(String title, String author, String isbn)
    {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    void borrowBook()
    {
        if (!isBorrowed)
        {
            isBorrowed = true;
            totalBooks--;
            System.out.println("Book borrowed successfully");
        }
        else
        {
            System.out.println("Book is already borrowed");
        }
    }

    void returnBook()
    {
        if (isBorrowed)
        {
            isBorrowed = false;
            totalBooks++;
            System.out.println("Book returned successfully");
        }
        else
        {
            System.out.println("This book was not borrowed");
        }
    }

    void display()
    {
        System.out.println("Title  : " + title);
        System.out.println("Author : " + author);
        System.out.println("ISBN   : " + isbn);
        System.out.println("Status : " + (isBorrowed ? "Borrowed" : "Available"));
        System.out.println("---------------------------");
    }

    static int getTotalBooks()
    {
        return totalBooks;
    }

    static Book searchByIsbn(Book[] books, String searchIsbn)
    {
        for (Book b : books)
        {
            if (b.isbn.equals(searchIsbn))
            {
                return b;
            }
        }
        return null;
    }

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        Book[] books = {
            new Book("Don Quixote","Miguel de Cervantes","9781556702013"),
            new Book("A Tale of Two Cities","Charles Dickens","9781435171480"),
            new Book("The Little Prince","Antoine de Saint-Exupéry","9780156012195"),
            new Book("1984","George Orwell","9780451524935"),
            new Book("How to Win Friends and Influence People","Dale Carnegie","9781439167361")
        };

        int choice;

        do
        {
            System.out.println("\n===== LIBRARY MENU =====");
            System.out.println("1. Display all books");
            System.out.println("2. Search book by ISBN");
            System.out.println("3. Borrow a book");
            System.out.println("4. Return a book");
            System.out.println("5. Show total available books");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice)
            {
                case 1:
                    for (Book b : books)
                        b.display();
                    break;

                case 2:
                    System.out.print("Enter ISBN to search: ");
                    String searchIsbn = sc.nextLine();
                    Book found = searchByIsbn(books, searchIsbn);

                    if (found != null)
                        found.display();
                    else
                        System.out.println("Book not found");
                    break;

                case 3:
                    System.out.print("Enter ISBN to borrow: ");
                    String borrowIsbn = sc.nextLine();
                    Book borrowBook = searchByIsbn(books, borrowIsbn);

                    if (borrowBook != null)
                        borrowBook.borrowBook();
                    else
                        System.out.println("Book not found");
                    break;

                case 4:
                    System.out.print("Enter ISBN to return: ");
                    String returnIsbn = sc.nextLine();
                    Book returnBook = searchByIsbn(books, returnIsbn);

                    if (returnBook != null)
                        returnBook.returnBook();
                    else
                        System.out.println("Book not found");
                    break;

                case 5:
                    System.out.println("Total available books: " + Book.getTotalBooks());
                    break;

                case 6:
                    System.out.println("Exiting Library System...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 6);

        sc.close();
    }
}