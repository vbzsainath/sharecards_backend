package com.venturebiz.sharecards.model;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.Data;

@Entity
@Data
public class BussinessCard {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	private String designation;
	
	private String address;
	
	private String companyName;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "business_category_id")
	@JsonIgnore
	private BusinessCategory businessCategory;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "sub_business_category_id")
	@JsonIgnore
	private SubBusinessCategory subBusinessCategory;
	
	private String businessDescription;
	
	private String keywords;
	
	private String companyLogoPath;
	
	private String companyWebsite;
	
	private String whatsApp;
	
	private String linkedIn;
	
	private String instagram;
	
	private String facebook;
	
	private String youTube;
	
	private String twitter;
	
	private String uploadPhysicalCardPath;
	
	
	private String templateName;
	
	private String templateId;

	
	  @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "user_id", nullable = false, unique = true)
	    @JsonIgnore
	    private User user;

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
