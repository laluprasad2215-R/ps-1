import org.junit.Test;
import static org.junit.Assert.*;

public class NumberGuessGameTest {

    @Test
    public void testTooLow() {
        NumberGuessGame game = new NumberGuessGame(50);
        assertEquals("Too Low", game.checkGuess(30));
    }

    @Test
    public void testTooHigh() {
        NumberGuessGame game = new NumberGuessGame(50);
        assertEquals("Too High", game.checkGuess(70));
    }

    @Test
    public void testCorrect() {
        NumberGuessGame game = new NumberGuessGame(50);
        assertEquals("Correct", game.checkGuess(50));
    }
}