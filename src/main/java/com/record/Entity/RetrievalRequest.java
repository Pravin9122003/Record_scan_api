package com.record.Entity;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity // This tells Spring Boot: "Create a database table for this class"
public class RetrievalRequest {

    @Id // This is the Primary Key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment the ID (1, 2, 3...)
    private Long id;

    private String patientName;
    private String status; // e.g., "PENDING", "RECORDS_RECEIVED"

    // Empty constructor (JPA requires this)
    public RetrievalRequest() {}

    // Constructor with fields
    public RetrievalRequest(String patientName, String status) {
        this.patientName = patientName;
        this.status = status;
    }

    // Getters and Setters 
    // (In Eclipse: Right-click -> Source -> Generate Getters and Setters -> Select All -> Generate)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}