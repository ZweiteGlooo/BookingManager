import model.Book;
import model.BookingManager;

public class BookingManagerTest {

    BookingManager bookingManager;
    Book book1;
    Book book2;
    Book book3;

    void setupStage1(){
        bookingManager = new BookingManager();
        book1 = new Book("AB12", "Libro 1", true);
        book2 = new Book("CD34", "Libro 2", false);
        book3 = new Book("EF56", "Libro 3", true);
        bookingManager.getBooks().add(book1);
        bookingManager.getBooks().add(book2);
        bookingManager.getBooks().add(book3);
    }

    void setupStage2(){
        bookingManager = new BookingManager();
    }

    void setupStage3(){
        bookingManager = new BookingManager();
        book1 = new Book("AB12", "Libro 1", true);
        bookingManager.getBooks().add(book1);
    }

    void setupStage4(){
        bookingManager = new BookingManager();
        book2 = new Book("CD34", "Libro 2", false);
        bookingManager.getBooks().add(book2);
    }

    @Test
    void addBookTest(){

    }
}
