package com.venturebiz.sharecards.model;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class SubBusinessCategory {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	private String subCategoryName;


		@ManyToOne(fetch = FetchType.LAZY)
		@JoinColumn(name = "business_category_id", nullable = false)
//	    @JsonIgnore
	    private BusinessCategory businessCategory;

		@CreationTimestamp
		private LocalDateTime createdOn;

		@UpdateTimestamp
		private LocalDateTime updatedOn;
		
	    private LocalDateTime deletedOn;

	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "user_id")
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
	    
	    
	    
	 
}
