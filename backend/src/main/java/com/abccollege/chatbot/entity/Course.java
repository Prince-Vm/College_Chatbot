package com.abccollege.chatbot.entity;
import jakarta.persistence.*;
@Entity @Table(name="courses") public class Course {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; @Column(nullable=false,unique=true) private String name; private String duration; private String eligibility; private String fees; private Integer seats; @Column(length=2000) private String careerOpportunities;
 public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;} public String getDuration(){return duration;} public void setDuration(String v){duration=v;} public String getEligibility(){return eligibility;} public void setEligibility(String v){eligibility=v;} public String getFees(){return fees;} public void setFees(String v){fees=v;} public Integer getSeats(){return seats;} public void setSeats(Integer v){seats=v;} public String getCareerOpportunities(){return careerOpportunities;} public void setCareerOpportunities(String v){careerOpportunities=v;}
}
