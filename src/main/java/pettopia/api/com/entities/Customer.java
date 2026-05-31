package pettopia.api.com.entities;


import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer customerId;

    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String address;
    private String city;
    private String country;
    private String postcode;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    /**
     * Indicates the current account status of the customer.
     * <p>
     * This field uses the {@link Status} enum, which can take one of the following values:
     * <ul>
     *   <li><b>active</b> – the customer account is active and can place orders</li>
     *   <li><b>inactive</b> – the account exists but is temporarily disabled</li>
     *   <li><b>banned</b> – the customer is prohibited from using the service</li>
     * </ul>
     *
     * The default value is {@code Status.active}, ensuring that new customers
     * are automatically marked as active when created, unless a different
     * status is explicitly specified. This mirrors the database column default
     * of 'active'.
     */
    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private Status status = Status.active;

    @Lob
    private String notes;

    private Boolean marketingOptIn;
    private String passwordHash;

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JsonManagedReference("customer-orders")
    private List<Order> orders;

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JsonManagedReference("customer-reviews")
    private List<Review> reviews;

    public Customer(Integer customerId, String firstName, String lastName, String email, String phone, String address, String city, String country, String postcode, LocalDateTime createdAt, LocalDateTime updatedAt, Status status, String notes, Boolean marketingOptIn, String passwordHash, List<Order> orders, List<Review> reviews) {
        this.customerId = customerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.city = city;
        this.country = country;
        this.postcode = postcode;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.status = status;
        this.notes = notes;
        this.marketingOptIn = marketingOptIn;
        this.passwordHash = passwordHash;
        this.orders = orders;
        this.reviews = reviews;
    }

    public Customer() {
    }


    public enum Status {
        active,
        inactive,
        banned
    }

    public Integer getCustomerId() {
        return this.customerId;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public String getEmail() {
        return this.email;
    }

    public String getPhone() {
        return this.phone;
    }

    public String getAddress() {
        return this.address;
    }

    public String getCity() {
        return this.city;
    }

    public String getCountry() {
        return this.country;
    }

    public String getPostcode() {
        return this.postcode;
    }

    public LocalDateTime getCreatedAt() {
        return this.createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return this.updatedAt;
    }

    public Status getStatus() {
        return this.status;
    }

    public String getNotes() {
        return this.notes;
    }

    public Boolean getMarketingOptIn() {
        return this.marketingOptIn;
    }

    public String getPasswordHash() {
        return this.passwordHash;
    }

    public List<Order> getOrders() {
        return this.orders;
    }

    public List<Review> getReviews() {
        return this.reviews;
    }

    public void setCustomerId(Integer customerId) {
        this.customerId = customerId;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public void setPostcode(String postcode) {
        this.postcode = postcode;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public void setMarketingOptIn(Boolean marketingOptIn) {
        this.marketingOptIn = marketingOptIn;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "customerId=" + customerId +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", address='" + address + '\'' +
                ", city='" + city + '\'' +
                ", country='" + country + '\'' +
                ", postcode='" + postcode + '\'' +
                ", status=" + status +
                ", notes='" + notes + '\'' +
                ", marketingOptIn=" + marketingOptIn +
                '}';
    }
}
