package jp.co.metateam.library.model;

import java.sql.Timestamp;
import java.util.Date;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "rental_manage")
public class RentalManage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "employee_id", nullable = false)
    private String employeeId;

    @Column(name = "status", nullable = false)
    private Integer status;

    @Column(name = "expected_rental_on")
    private Date expectedRentalOn;

    @Column(name = "expected_return_on")
    private Date expectedReturnOn;

    @Column(name = "rentaled_at")
    private Timestamp rentaledAt;

    @Column(name = "returned_at")
    private Timestamp returnedAt;

    @Column(name = "canceled_at")
    private Timestamp canceledAt;

    @ManyToOne
    @JoinColumn(name = "stock_id", referencedColumnName = "id", nullable = false)
    private Stock stock;

    public Long getId() {
        return id;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public Integer getStatus() {
        return status;
    }

    public Date getExpectedRentalOn() {
        return expectedRentalOn;
    }

    public Date getExpectedReturnOn() {
        return expectedReturnOn;
    }

    public Timestamp getRentaledAt() {
        return rentaledAt;
    }

    public Timestamp getReturnedAt() {
        return returnedAt;
    }

    public Timestamp getCanceledAt() {
        return canceledAt;
    }

    public Stock getStock() {
        return stock;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public void setExpectedRentalOn(Date expectedRentalOn) {
        this.expectedRentalOn = expectedRentalOn;
    }

    public void setExpectedReturnOn(Date expectedReturnOn) {
        this.expectedReturnOn = expectedReturnOn;
    }

    public void setRentaledAt(Timestamp rentaledAt) {
        this.rentaledAt = rentaledAt;
    }

    public void setReturnedAt(Timestamp returnedAt) {
        this.returnedAt = returnedAt;
    }

    public void setCanceledAt(Timestamp canceledAt) {
        this.canceledAt = canceledAt;
    }

    public void setStock(Stock stock) {
        this.stock = stock;
    }
}