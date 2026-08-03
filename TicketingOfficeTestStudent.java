import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;


public class TicketingOfficeTestStudent {


    @Test
    public void testConstructor() {


        TicketingOffice office = new TicketingOffice(
                "White",
                30.0,
                20.0,
                "office.png"
        );


        assertEquals("White", office.getColor());
        assertEquals(30.0, office.getLength());
        assertEquals(20.0, office.getWidth());
        assertEquals("Ticketing Office", office.getBuildingType());
        assertEquals("office.png", office.getImagePath());

    }



    @Test
    public void testSetSize() {


        TicketingOffice office = new TicketingOffice(
                "White",
                30.0,
                20.0,
                "office.png"
        );


        office.setSize(50.0, 40.0);


        assertEquals(50.0, office.getLength());
        assertEquals(40.0, office.getWidth());

    }



    @Test
    public void testSetColor() {


        TicketingOffice office = new TicketingOffice(
                "White",
                30.0,
                20.0,
                "office.png"
        );


        office.setColor("Gray");


        assertEquals("Gray", office.getColor());

    }



    @Test
    public void testSetBuildingType() {


        TicketingOffice office = new TicketingOffice(
                "White",
                30.0,
                20.0,
                "office.png"
        );


        office.setBuildingType("Front Office");


        assertEquals("Front Office", office.getBuildingType());

    }



    @Test
    public void testToString() {


        TicketingOffice office = new TicketingOffice(
                "White",
                30.0,
                20.0,
                "office.png"
        );


        String result = office.toString();


        assertTrue(result.contains("Ticketing Office"));
        assertTrue(result.contains("White"));

    }

}