package com.venturebiz.sharecards.model;



import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "users")
public class User {
	

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

//    @Column(unique = true, nullable = false)
    private String phoneNumber;  

    private int otp;

    @Enumerated(EnumType.STRING)
    private Role role;
    
    
    private LocalDateTime createdOn;
    
    private LocalDateTime updatedOn;
    
    private LocalDateTime deleteOn;
    
    
    @PrePersist
    public void onCreate() {
        this.createdOn = LocalDateTime.now();
        this.updatedOn = LocalDateTime.now();
    }

    @PreUpdate
    public void onUpdate() {
        this.updatedOn = LocalDateTime.now();
    }
    
   
}