import org.example.original.inputController;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

public class unitTests {
    inputController controller = new inputController();

    // ✅ happy path
    @Test
    void validComment() {
        ResponseEntity<String> response = controller.addComment("Hello world", 5);
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    // ✅ null branch
    @Test
    void nullText() {
        ResponseEntity<String> response = controller.addComment(null, 5);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }

    // ✅ length < 3
    @Test
    void tooShortText() {
        ResponseEntity<String> response = controller.addComment("Hi", 5);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }

    // ✅ length > 300
    @Test
    void tooLongText() {
        String text = "a".repeat(301);
        ResponseEntity<String> response = controller.addComment(text, 5);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }

    // ✅ boundary: exactly 3 chars (важно для branch!)
    @Test
    void exactlyMinLength() {
        ResponseEntity<String> response = controller.addComment("abc", 5);
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    // ✅ boundary: exactly 300 chars
    @Test
    void exactlyMaxLength() {
        String text = "a".repeat(300);
        ResponseEntity<String> response = controller.addComment(text, 5);
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    // ✅ rating < 1
    @Test
    void invalidRatingLow() {
        ResponseEntity<String> response = controller.addComment("Valid text", 0);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }

    // ✅ rating > 10
    @Test
    void invalidRatingHigh() {
        ResponseEntity<String> response = controller.addComment("Valid text", 11);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }

    // ✅ boundary rating = 1
    @Test
    void ratingMinBoundary() {
        ResponseEntity<String> response = controller.addComment("Valid text", 1);
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    // ✅ boundary rating = 10
    @Test
    void ratingMaxBoundary() {
        ResponseEntity<String> response = controller.addComment("Valid text", 10);
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    // ✅ invalid characters
    @Test
    void invalidCharactersSemicolon() {
        ResponseEntity<String> response = controller.addComment("Hello;", 5);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }

    // ✅ ещё один символ (важно для decision coverage regex)
    @Test
    void invalidCharactersQuote() {
        ResponseEntity<String> response = controller.addComment("Hello\"", 5);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }

    @Test
    void validCharacters() {
        ResponseEntity<String> response = controller.addComment("Clean text 123", 5);
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

}
