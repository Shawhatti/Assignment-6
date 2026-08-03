
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;


public class LionJUnitTestStudent {


    @Test
    public void testConstructorAndGetters() {

        Lion lion = new Lion(
                "Simba",
                5,
                "African Lion",
                "Gold",
                "lion.png"
        );


        assertEquals("Simba", lion.getName());
        assertEquals(5, lion.getAge());
        assertEquals("African Lion", lion.getSpecies());
        assertEquals("Gold", lion.getColor());
        assertEquals("lion.png", lion.getImagePath());
    }



    @Test
    public void testToString() {

        Lion lion = new Lion(
                "Simba",
                5,
                "African Lion",
                "Gold",
                "lion.png"
        );


        assertTrue(lion.toString().contains("Simba"));
        assertTrue(lion.toString().contains("African Lion"));
    }



    @Test
    public void testActions() {

        Lion lion = new Lion(
                "Simba",
                5,
                "African Lion",
                "Gold",
                "lion.png"
        );


        assertDoesNotThrow(() -> lion.makeSound());
        assertDoesNotThrow(() -> lion.move());
    }

}