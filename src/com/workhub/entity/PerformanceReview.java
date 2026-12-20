package com.workhub.entity;

import com.workhub.exception.ValidationException;

public class PerformanceReview extends BaseEntity implements Validatable {

    private int reviewID;
    private Employee employee;
    private Employee reviewer;
    private int rating;
    private String comments;
    private boolean submitted;

    public PerformanceReview() {
    }

    public PerformanceReview(int reviewID, Employee employee, Employee reviewer,
                             int rating, String comments) throws ValidationException {
        this.reviewID = reviewID;
        setEmployee(employee);
        setReviewer(reviewer);
        setRating(rating);
        this.comments = comments;
    }

    public int getReviewID() {
        return reviewID;
    }

    public void setReviewID(int reviewID) {
        this.reviewID = reviewID;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) throws ValidationException {
        if (employee == null) {
            throw new ValidationException("Review must be about an employee");
        }
        this.employee = employee;
    }

    public Employee getReviewer() {
        return reviewer;
    }

    public void setReviewer(Employee reviewer) throws ValidationException {
        if (reviewer == null) {
            throw new ValidationException("Review must have a reviewer");
        }
        this.reviewer = reviewer;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) throws ValidationException {
        if (rating < 1 || rating > 5) {
            throw new ValidationException("Rating must be between 1 and 5 (got " + rating + ")");
        }
        this.rating = rating;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public boolean isSubmitted() {
        return submitted;
    }

    public void submit() throws ValidationException {
        validate();
        submitted = true;
    }

    @Override
    public void validate() throws ValidationException {
        if (employee == null || reviewer == null) {
            throw new ValidationException("Review needs both an employee and a reviewer");
        }
        if (employee == reviewer) {
            throw new ValidationException("An employee cannot review themselves");
        }
        if (rating < 1 || rating > 5) {
            throw new ValidationException("Rating must be between 1 and 5 (got " + rating + ")");
        }
    }

    @Override
    public int getId() {
        return reviewID;
    }

    @Override
    public String describe() {
        return "Review #" + reviewID + " of " + (employee == null ? "?" : employee.getFirstName())
                + " by " + (reviewer == null ? "?" : reviewer.getFirstName())
                + ", rating " + rating + (submitted ? " [Submitted]" : " [Draft]");
    }
}