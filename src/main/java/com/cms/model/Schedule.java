package com.cms.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "schedule")
public class Schedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "schedule_id")
    private Long scheduleId;
    
    @Column(name = "paper_id")
    private Integer paperId;  // ✅ Changed to Integer (matches INT in SQL)
    
    @Column(name = "session_name")
    private String sessionName;
    
    @Column(name = "presenter_id")  // ✅ Changed from "presenter" to "presenter_id"
    private Integer presenter;  // ✅ Changed to Integer (matches INT in SQL)
    
    
    @Column(name = "time")
    private String time;  // ✅ SQL has TIME type
    
    @Column(name = "room")
    private String room;
}