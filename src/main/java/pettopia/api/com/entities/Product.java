package pettopia.api.com.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer productId;

    private String name;

    @Lob
    private String description;

    private BigDecimal price;


    private LocalDate dateAdded;
    private Integer stockQuantity;
    private BigDecimal discountPrice;
    private Boolean isActive;
    private Boolean discontinued;

    @Lob
    private String imageGallery;

    private String thumbUrl;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JsonManagedReference("product-reviews")
    private List<Review> reviews;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL)
    @JsonManagedReference("product-items")
    private List<OrderItem> orderItems;

    @ManyToOne
    @JoinColumn(name = "categogy_id", nullable = false)
    @JsonBackReference //Prevents circular reference when serializing Category → Product
    private Category category;

    public Product(Integer productId, String name, String description, BigDecimal price, LocalDate dateAdded, Integer stockQuantity, BigDecimal discountPrice, Boolean isActive, Boolean discontinued, String imageGallery, String thumbUrl, List<Review> reviews, List<OrderItem> orderItems, Category category) {
        this.productId = productId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.dateAdded = dateAdded;
        this.stockQuantity = stockQuantity;
        this.discountPrice = discountPrice;
        this.isActive = isActive;
        this.discontinued = discontinued;
        this.imageGallery = imageGallery;
        this.thumbUrl = thumbUrl;
        this.reviews = reviews;
        this.orderItems = orderItems;
        this.category = category;
    }

    public Product() {

    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public void setDateAdded(LocalDate dateAdded) {
        this.dateAdded = dateAdded;
    }

    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public void setDiscountPrice(BigDecimal discountPrice) {
        this.discountPrice = discountPrice;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public void setDiscontinued(Boolean discontinued) {
        this.discontinued = discontinued;
    }

    public void setImageGallery(String imageGallery) {
        this.imageGallery = imageGallery;
    }

    public void setThumbUrl(String thumbUrl) {
        this.thumbUrl = thumbUrl;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }


    public Integer getProductId() {
        return this.productId;
    }

    public String getName() {
        return this.name;
    }

    public String getDescription() {
        return this.description;
    }

    public BigDecimal getPrice() {
        return this.price;
    }

    public Category getCategory() {
        return this.category;
    }

    public LocalDate getDateAdded() {
        return this.dateAdded;
    }

    public Integer getStockQuantity() {
        return this.stockQuantity;
    }

    public BigDecimal getDiscountPrice() {
        return this.discountPrice;
    }

    public Boolean getIsActive() {
        return this.isActive;
    }

    public Boolean getDiscontinued() {
        return this.discontinued;
    }

    public String getImageGallery() {
        return this.imageGallery;
    }

    public String getThumbUrl() {
        return this.thumbUrl;
    }

    public List<Review> getReviews() {
        return this.reviews;
    }
    public List<OrderItem> getOrderItems() {
        return this.orderItems;
    }


    @Override
    public String toString() {
        return "Product{" +
                "productId=" + productId +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", price=" + price +
                ", stockQuantity=" + stockQuantity +
                ", discountPrice=" + discountPrice +
                ", isActive=" + isActive +
                ", discontinued=" + discontinued +
                ", category=" + category +
                '}';
    }
}
