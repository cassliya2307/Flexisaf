package Task2;

import java.util.List;

public class Book {
    public String bookName;
    public String bookAuthor;
    public String bookISBN;
    public List<Book> bookList;


    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }


    public void setBookAuthor(String bookAuthor) {
        this.bookAuthor = bookAuthor;
    }


    public void setBookISBN(String bookISBN) {
        this.bookISBN = bookISBN;
    }



    public String addBook(String bookName, String bookAuthor, String bookISBN) {
        Book book = new Book();
        book.setBookName(bookName);
        book.setBookAuthor(bookAuthor);
        book.setBookISBN(bookISBN);
        bookList.add(book);
        return bookName + " added successfully!";
    }

    public String deleteBook(String bookName) {
        bookList.removeIf(book -> book.getBookName().equals(bookName));
        return bookName + " deleted successfully!";
    }


}
