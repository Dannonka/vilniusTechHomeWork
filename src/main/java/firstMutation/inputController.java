package firstMutation;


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

        //change == to !=
        if (text != null) {
            return ResponseEntity.badRequest().body("Text is null");
        }

        int length = text.length();


//        change operators
        if (length < 3 || length > 300) {
            return ResponseEntity.badRequest().body("Invalid length");
        }

        //        change operators
        if (rating < 1 || rating > 10) {
            return ResponseEntity.badRequest().body("Invalid rating");
        }

        //add negation
        if (!text.matches(".*[\"'\\\\;,.()%].*")) {
            return ResponseEntity.badRequest().body("Invalid characters");
        }

        return ResponseEntity.ok("Saved");
    }
}
