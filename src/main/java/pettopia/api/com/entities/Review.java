package pettopia.api.com.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "reviews")
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer reviewId;

    @ManyToOne
    @JoinColumn(name = "product_id")
    @JsonBackReference("product-reviews")
    private Product product;


    @ManyToOne
    @JoinColumn(name = "customer_id")
    @JsonBackReference("customer-reviews")
    private Customer customer;



    private Integer rating;

    @Lob
    private String comment;

    private LocalDate reviewDate;
    private Boolean isFlagged;
    private String ipAddress;
    private String flagReason;

    public Review(Integer reviewId, Product product, Customer customer, Integer rating, String comment, LocalDate reviewDate, Boolean isFlagged, String ipAddress, String flagReason) {
        this.reviewId = reviewId;
        this.product = product;
        this.customer = customer;
        this.rating = rating;
        this.comment = comment;
        this.reviewDate = reviewDate;
        this.isFlagged = isFlagged;
        this.ipAddress = ipAddress;
        this.flagReason = flagReason;
    }

    public Review() {
    }

    public void setReviewId(Integer reviewId) {
        this.reviewId = reviewId;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public void setReviewDate(LocalDate reviewDate) {
        this.reviewDate = reviewDate;
    }

    public void setIsFlagged(Boolean isFlagged) {
        this.isFlagged = isFlagged;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public void setFlagReason(String flagReason) {
        this.flagReason = flagReason;
    }

    public Integer getReviewId() {
        return this.reviewId;
    }

    public Product getProduct() {
        return this.product;
    }

    public Customer getCustomer() {
        return this.customer;
    }

    public Integer getRating() {
        return this.rating;
    }

    public String getComment() {
        return this.comment;
    }

    public LocalDate getReviewDate() {
        return this.reviewDate;
    }

    public Boolean getIsFlagged() {
        return this.isFlagged;
    }

    public String getIpAddress() {
        return this.ipAddress;
    }

    public String getFlagReason() {
        return this.flagReason;
    }

    @Override
    public String toString() {
        return "Review{" +
                "reviewId=" + reviewId +
                ", rating=" + rating +
                ", comment='" + comment + '\'' +
                ", reviewDate=" + reviewDate +
                ", isFlagged=" + isFlagged +
                ", ipAddress='" + ipAddress + '\'' +
                ", flagReason='" + flagReason + '\'' +
                '}';
    }
}
