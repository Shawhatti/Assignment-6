import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;


public class ClerkTestStudent {


    @Test
    public void testConstructor() {

        Clerk clerk = new Clerk(
                "Bob",
                40,
                10,
                "Ticket Clerk",
                "clerk.png"
        );


        assertEquals("Bob", clerk.getName());
        assertEquals(40, clerk.getAge());
        assertEquals(10, clerk.getYearsWorked());
        assertEquals("Ticket Clerk", clerk.getJob());
        assertEquals("clerk.png", clerk.getImagePath());

    }



    @Test
    public void testToString() {

        Clerk clerk = new Clerk(
                "Bob",
                40,
                10,
                "Ticket Clerk",
                "clerk.png"
        );


        assertTrue(clerk.toString().contains("Clerk"));
        assertTrue(clerk.toString().contains("Bob"));

    }

}