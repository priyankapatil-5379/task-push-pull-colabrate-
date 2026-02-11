 package loop;
 import java.util.Scanner;

 class LibraryBooks {

     String libraryName;
     String[] bookNames;
     int[] bookIds;
     boolean[] isIssued;
     int totalBooks;

     Scanner sc = new Scanner(System.in);

     void getLibraryDetails() {
         System.out.print("Enter Library Name: ");
         libraryName = sc.nextLine();

         System.out.print("Enter Total Number of Books: ");
         totalBooks = sc.nextInt();
         sc.nextLine();

         bookNames = new String[totalBooks];
         bookIds = new int[totalBooks];
         isIssued = new boolean[totalBooks];

         for (int i = 0; i < totalBooks; i++) {
             System.out.println("Enter details for Book " + (i + 1));
             System.out.print("Book ID: ");
             bookIds[i] = sc.nextInt();
             sc.nextLine();

             System.out.print("Book Name: ");
             bookNames[i] = sc.nextLine();

             isIssued[i] = false;
         }
     }

     void issueBook(int bookId) {
         boolean found = false;

         for (int i = 0; i < totalBooks; i++) {
             if (bookIds[i] == bookId) {
                 found = true;
                 if (!isIssued[i]) {
                     isIssued[i] = true;
                     System.out.println("Book '" + bookNames[i] + "' has been issued.");
                 } else {
                     System.out.println("Book is already issued.");
                 }
                 break;
             }
         }

         if (!found) {
             System.out.println("Book ID not found.");
         }
     }

     void displayBooks() {
         System.out.println("Library Name: " + libraryName);
         System.out.println("Book Details:");

         for (int i = 0; i < totalBooks; i++) {
             System.out.println(
                 "ID: " + bookIds[i] +
                 ", Name: " + bookNames[i] +
                 ", Issued: " + (isIssued[i] ? "Yes" : "No")
             );
         }
     }

     void searchBook(String bookName) {
         boolean found = false;

         for (int i = 0; i < totalBooks; i++) {
             if (bookNames[i].equalsIgnoreCase(bookName)) {
                 found = true;
                 System.out.println("Book Found!");
                 System.out.println("ID: " + bookIds[i]);
                 System.out.println("Issued: " + (isIssued[i] ? "Yes" : "No"));
                 break;
             }
         }

         if (!found) {
             System.out.println("Book not found.");
         }
     }

     public static void main(String[] args) {
         LibraryBooks lib = new LibraryBooks();

         lib.getLibraryDetails();
         lib.displayBooks();

         System.out.print("Enter Book Name to Search: ");
         String searchName = lib.sc.nextLine();
         lib.searchBook(searchName);

         System.out.print("Enter Book ID to Issue: ");
         int issueId = lib.sc.nextInt();
         lib.issueBook(issueId);

         lib.displayBooks();

         lib.sc.close();
     }
 }
