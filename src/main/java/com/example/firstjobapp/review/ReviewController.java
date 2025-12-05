package com.example.firstjobapp.review;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/companies/{companyid}")
public class ReviewController {
    private ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @GetMapping("/reviews")
    public ResponseEntity<List<Review>> findAllByCompanyId(@PathVariable Long companyid) {
        return new ResponseEntity<>(reviewService.findAll(companyid), HttpStatus.OK);

    }

    @PostMapping("/reviews")
    public ResponseEntity<String> createReview(@PathVariable Long companyid,@RequestBody Review review) {
        boolean isReviewSaved=reviewService.createReview(companyid,review);

        if(isReviewSaved){
            return new ResponseEntity<>("review saved successfully", HttpStatus.OK);
        }
        else
          return new ResponseEntity<>("review not saved", HttpStatus.BAD_REQUEST);
    }

    @GetMapping("/reviews/{reviewId}")
    public ResponseEntity<Review> getReviewById(@PathVariable Long companyid,@PathVariable Long reviewId) {

        return new ResponseEntity<>(reviewService.getReviewById(companyid,reviewId),HttpStatus.OK);
    }

    @PutMapping("/reviews/{reviewId}")
    public ResponseEntity<String> updateReview(@PathVariable Long companyid,@PathVariable Long reviewId,@RequestBody Review review) {
        boolean updated= reviewService.updateReview(companyid,reviewId,review);
        if(updated)
            return new ResponseEntity<>("review updated successfully", HttpStatus.OK);
        return new ResponseEntity<>("review not updated", HttpStatus.BAD_REQUEST);
    }

    @DeleteMapping("/reviews/{reviewId}")
    public ResponseEntity<String> deleteReview(@PathVariable Long companyid,@PathVariable Long reviewId) {
        boolean deleted=reviewService.deleteReview(companyid,reviewId);
        if(deleted) return new ResponseEntity<>("review deleted successfully", HttpStatus.OK);
        else return new ResponseEntity<>("review not deleted", HttpStatus.BAD_REQUEST);
    }
}
