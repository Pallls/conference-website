package com.cms.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "notification")  // ✅ Capital N to match SQL
public class Notification {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "notif_id")  // ✅ Your SQL has "notif_id" (with 'i')
    private Long notfId;
    
    @Column(name = "title")
    private String title;
    
    @Column(name = "message")
    private String message;
    
    @Column(name = "data_sent")  // ✅ Your SQL has "data_sent"
    private String dataSent;
    
    @Column(name = "status")
    private String status;
}