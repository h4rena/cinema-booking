package com.cinema.booking.model;

import jakarta.persistence.*;

@Entity
@Table(name = "feature")
public class Feature {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "feature_id")
    private Integer featureId;
    
    @ManyToOne
    @JoinColumn(name = "type_id")
    private FeatureType featureType;
    
    @Column(name = "feature_name", length = 100)
    private String featureName;
    
    @Column(name = "feature_description", length = 500)
    private String featureDescription;
    
    public Feature() {}
    
    public Integer getFeatureId() { return featureId; }
    public void setFeatureId(Integer featureId) { this.featureId = featureId; }
    public FeatureType getFeatureType() { return featureType; }
    public void setFeatureType(FeatureType featureType) { this.featureType = featureType; }
    public String getFeatureName() { return featureName; }
    public void setFeatureName(String featureName) { this.featureName = featureName; }
    public String getFeatureDescription() { return featureDescription; }
    public void setFeatureDescription(String featureDescription) { this.featureDescription = featureDescription; }
}