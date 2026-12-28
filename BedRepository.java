package com.smartcare.smartcare.repository;

import com.smartcare.smartcare.entity.Bed;
import com.smartcare.smartcare.entity.BedStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BedRepository extends JpaRepository<Bed, String> {
    List<Bed> findByWard_WardId(Integer wardId);
    List<Bed> findByBedStatus(BedStatus status);
}

