package com.cms.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "papersubmission")
public class PaperSubmission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "paper_id")
    private Long submissionId;
    
    @Column(name = "title")
    private String title;
    
    @Column(name = "abstract")  // ✅ Changed from "abstract_text" to "abstract"
    private String abstractText;
    
    @Column(name = "file_path")
    private String filePath;
    
    @Column(name = "submission_date")
    private String submissionDate;
    
    @Column(name = "status")
    private String status;

    @JsonBackReference(value = "user-papersubmissions")
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @JsonBackReference(value = "conference-papersubmissions")
    @ManyToOne
    @JoinColumn(name = "conf_id")
    private Conference conference;
}