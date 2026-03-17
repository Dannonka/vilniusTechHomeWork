package org.example.original;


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

        if (text == null) {
            return ResponseEntity.badRequest().body("Text is null");
        }

        int length = text.length();

        if (length < 3 || length > 300) {
            return ResponseEntity.badRequest().body("Invalid length");
        }

        if (rating < 1 || rating > 10) {
            return ResponseEntity.badRequest().body("Invalid rating");
        }

        if (text.matches(".*[\"'\\\\;,.()%].*")) {
            return ResponseEntity.badRequest().body("Invalid characters");
        }

        return ResponseEntity.ok("Saved");
    }
}
