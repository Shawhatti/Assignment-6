import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;


public class ArenaTestStudent {


    @Test
    public void testConstructor() {

        Arena arena = new Arena(
                "Red",
                100.0,
                50.0,
                "arena.png"
        );


        assertEquals("Red", arena.getColor());
        assertEquals(100.0, arena.getLength());
        assertEquals(50.0, arena.getWidth());
        assertEquals("Arena", arena.getBuildingType());
        assertEquals("arena.png", arena.getImagePath());

    }



    @Test
    public void testSetSize() {

        Arena arena = new Arena(
                "Red",
                100.0,
                50.0,
                "arena.png"
        );


        arena.setSize(200.0, 75.0);


        assertEquals(200.0, arena.getLength());
        assertEquals(75.0, arena.getWidth());

    }



    @Test
    public void testSetColor() {

        Arena arena = new Arena(
                "Red",
                100.0,
                50.0,
                "arena.png"
        );


        arena.setColor("Blue");


        assertEquals("Blue", arena.getColor());

    }



    @Test
    public void testSetBuildingType() {

        Arena arena = new Arena(
                "Red",
                100.0,
                50.0,
                "arena.png"
        );


        arena.setBuildingType("Main Arena");


        assertEquals("Main Arena", arena.getBuildingType());

    }



    @Test
    public void testToString() {

        Arena arena = new Arena(
                "Red",
                100.0,
                50.0,
                "arena.png"
        );


        String result = arena.toString();


        assertTrue(result.contains("Arena"));
        assertTrue(result.contains("Red"));

    }

}