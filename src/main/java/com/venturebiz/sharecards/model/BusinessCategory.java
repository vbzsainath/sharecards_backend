package com.venturebiz.sharecards.model;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BusinessCategory {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	
	private String categoryName;
	
	

	    private LocalDateTime createdOn;
	    private LocalDateTime updatedOn;
	    private LocalDateTime deletedOn;

	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "created_by")
	    @JsonIgnore
	    private User createdBy;

	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "updated_by")
	    @JsonIgnore
	    private User updatedBy;

	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "deleted_by")
	    @JsonIgnore
	    private User deletedBy;
	    
	    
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
