package com.nt.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name="MP_ACTOR_TAB")
@Data
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
public class ActorEntity 
{
	
	//Normal properties 
    @Id
    @SequenceGenerator(name = "gen1",sequenceName = "ACTOR_SEQ",initialValue = 100,allocationSize = 1)
    @GeneratedValue(generator = "gen1",strategy = GenerationType.SEQUENCE)
	private Integer aid;
   
    @NonNull
    @Column(length = 30)
    private String aname;
   
    @NonNull
    @Column(length = 30)
    private String addrs;
    
    @NonNull
    @Column(length = 30)
    private String category;
   
   @NonNull
   private Double fees;
   
   
   // Meta-Data properties
   @Version
   private Integer  updateCount;
   
   @CreationTimestamp
   private LocalDateTime createdOn;
   
   @Column(length = 30)
   private String createdBy;
   
   @Column(length = 30)
   private String updatedBy;
   
   @Column(length = 30)
   private String active_SW="active";
	
}

























