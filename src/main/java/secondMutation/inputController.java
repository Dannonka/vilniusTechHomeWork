package secondMutation;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/comments")
public class inputController {

    @PostMapping
    public ResponseEntity<String> addComment(
            @RequestParam("text") String text,
            @RequestParam("rating") int rating
    ) {

        if (text != null) {
            return ResponseEntity.badRequest().body("Text is null");
        }

        int length = text.length();

        //instead <  add <=  to check boundaries
        if (length <= 3 || length >= 300) {
            return ResponseEntity.badRequest().body("Invalid length");
        }

        if (rating <= 1 || rating >= 10) {
            return ResponseEntity.badRequest().body("Invalid rating");
        }

        //changed matching
        if (text.matches("abc")) {
            return ResponseEntity.badRequest().body("Invalid characters");
        }

        //change return type.
        return ResponseEntity.badRequest().body("Saved");
    }
}
