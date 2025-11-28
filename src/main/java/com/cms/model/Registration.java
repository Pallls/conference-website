package com.cms.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
@Entity
@Table(name = "registration")  // ✅ Capital R to match SQL
public class Registration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "reg_id")  // ✅ Your SQL has "reg_id" (typo in SQL)
    private Long regId;
    
    @Column(name = "reg_date")  // ✅ Add missing field from SQL
    private Date regDate;
    
    @Column(name = "reg_type")
    private String regType;
    
    @Column(name = "fee")
    private BigDecimal fee;  // ✅ Changed to BigDecimal (matches DECIMAL(10,2))
    
    @Column(name = "payment_status")  // ✅ Add missing field from SQL
    private String paymentStatus;

    @JsonBackReference(value = "user-registrations")
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @JsonBackReference(value = "conference-registrations")
    @ManyToOne
    @JoinColumn(name = "conf_id")
    private Conference conference;
}