package com.example.firstjobapp.review.Impl;

import com.example.firstjobapp.company.Company;
import com.example.firstjobapp.review.Review;
import com.example.firstjobapp.review.ReviewRepository;
import com.example.firstjobapp.review.ReviewService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import com.example.firstjobapp.company.CompanyService;

@Service
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final CompanyService companyService;

    public ReviewServiceImpl(ReviewRepository reviewRepository, CompanyService companyService) {
        this.reviewRepository = reviewRepository;
        this.companyService = companyService;
    }

    @Override
    public List<Review> findAll(Long companyId) {
        return reviewRepository.findByCompanyId(companyId);
    }

    @Override
    public boolean createReview(Long companyid,Review review) {
        Company company=companyService.getCompanyById(companyid);
        if(company!=null){
            review.setCompany(company);
            reviewRepository.save(review);
            return true;
        }
        return false;

    }

    @Override
    public Review getReviewById(Long companyId,Long reviewId) {
        List<Review> reviews=reviewRepository.findByCompanyId(companyId);
        return reviews.stream().filter(review->review.getId().equals(reviewId)).findFirst().orElse(null);
    }

    @Override
    public boolean deleteReview(Long companyId,Long reviewId) {
        if(companyService.getCompanyById(companyId) != null &&
            reviewRepository.existsById(reviewId)) {
            Review review=reviewRepository.findById(reviewId).orElse(null);
            Company company=companyService.getCompanyById(companyId);
            company.getReviews().remove(review);
            review.setCompany(null);
            companyService.updateCompany(company,companyId);
            reviewRepository.deleteById(reviewId);
            return true;
        }
        return false;
    }

    @Override
    public boolean updateReview(Long companyId,Long reviewId,Review review) {
        if(companyService.getCompanyById(companyId) != null){
            review.setCompany(companyService.getCompanyById(companyId));
            review.setId(reviewId);
            reviewRepository.save(review);
            return true;
        }

        return false;
    }
}
