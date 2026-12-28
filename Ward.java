package com.smartcare.smartcare.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "ward")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Ward {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ward_id")
    private Integer wardId;

    @Column(name = "ward_name", nullable = false, unique = true, length = 50)
    private String wardName;

    @Column(name = "total_beds", nullable = false)
    private Integer totalBeds;

    @Transient
    private Integer availableBeds;

    @JsonIgnore
    @OneToMany(mappedBy = "ward", cascade = CascadeType.ALL, orphanRemoval = false)
    private List<Admission> admissions;

    @JsonIgnore
    @OneToMany(mappedBy = "ward")
    private List<Bed> beds;

    public boolean hasAvailableBed() {
        return availableBeds != null && availableBeds > 0;
    }

    public void reserveBed() {
        if (availableBeds == null || availableBeds <= 0) {
            throw new IllegalStateException("No available beds in ward " + wardName);
        }
        availableBeds--;
    }

    public void releaseBed() {
        if (availableBeds == null) {
            availableBeds = 0;
        } else if (availableBeds < totalBeds) {
            availableBeds++;
        }
    }
}
