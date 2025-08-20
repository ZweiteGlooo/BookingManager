import model.Book;
import model.BookingManager;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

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
        setupStage1();
        boolean result = bookingManager.addBook("AB12", "Libro 1", true);
        assertFalse(result);

        setupStage2();
        result = bookingManager.addBook("AB12", "Libro 1", true);
        assertTrue(result);

        setupStage3();
        result = bookingManager.addBook("AB12", "Libro 1", true);
        assertFalse(result);

        setupStage4();
        result = bookingManager.addBook("AB12", "Libro 1", true);
        assertTrue(result);
    }

    @Test
    void searchBookTest(){
        setupStage1();
        Book result = bookingManager.searchBook("AB12");
        assertNotNull(result);

        setupStage2();
        assertThrows(NullPointerException.class, () -> bookingManager.searchBook("AB12"));

        setupStage3();
        result = bookingManager.searchBook("AB12");
        assertNotNull(result);

        setupStage4();
        result = bookingManager.searchBook("AB12");
        assertNull(result);
    }

    @Test
    void reserveBookTest(){
        setupStage1();
        boolean result =  bookingManager.reserveBook("AB12");
        assertTrue(result);

        setupStage2();
        assertThrows(NullPointerException.class, () -> bookingManager.reserveBook("CD34"));

        setupStage3();
        result = bookingManager.reserveBook("CD34");
        assertFalse(result);

        setupStage4();
        result = bookingManager.reserveBook("CD34");
        assertFalse(result);
    }

    @Test
    void countAvailableBooksTest(){
        setupStage1();
        int result = bookingManager.countAvailableBooks();
        assertEquals(2, result);

        setupStage2();
        assertThrows(NullPointerException.class, () -> bookingManager.countAvailableBooks());

        setupStage3();
        result = bookingManager.countAvailableBooks();
        assertEquals(1, result);

        setupStage4();
        result = bookingManager.countAvailableBooks();
        assertEquals(0, result);
    }
}
