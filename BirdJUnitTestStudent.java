import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;


public class BirdJUnitTestStudent {


    @Test
    public void testConstructorAndGetters() {

        Bird bird = new Bird(
                "Tweety",
                2,
                "Canary",
                "Yellow",
                "bird.png"
        );


        assertEquals("Tweety", bird.getName());
        assertEquals(2, bird.getAge());
        assertEquals("Canary", bird.getSpecies());
        assertEquals("Yellow", bird.getColor());
        assertEquals("bird.png", bird.getImagePath());
    }



    @Test
    public void testToString() {

        Bird bird = new Bird(
                "Tweety",
                2,
                "Canary",
                "Yellow",
                "bird.png"
        );


        String result = bird.toString();


        assertTrue(result.contains("Tweety"));
        assertTrue(result.contains("Canary"));
    }



    @Test
    public void testMakeSoundAndMove() {

        Bird bird = new Bird(
                "Tweety",
                2,
                "Canary",
                "Yellow",
                "bird.png"
        );


        assertDoesNotThrow(() -> bird.makeSound());
        assertDoesNotThrow(() -> bird.move());
    }

}