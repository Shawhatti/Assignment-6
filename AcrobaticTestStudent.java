import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;


public class AcrobaticTestStudent {


    @Test
    public void testConstructor() {

        Acrobatic acrobat = new Acrobatic(
                "John",
                25,
                5,
                "Performer",
                "acrobat.png"
        );


        assertEquals("John", acrobat.getName());
        assertEquals(25, acrobat.getAge());
        assertEquals(5, acrobat.getYearsWorked());
        assertEquals("Performer", acrobat.getJob());

    }



    @Test
    public void testToString() {

        Acrobatic acrobat = new Acrobatic(
                "John",
                25,
                5,
                "Performer",
                "acrobat.png"
        );


        assertTrue(acrobat.toString().contains("Acrobatic"));

    }

}