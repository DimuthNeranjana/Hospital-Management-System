package com.smartcare.smartcare.repository;

import com.smartcare.smartcare.entity.Ward;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WardRepository extends JpaRepository<Ward, Integer> {
    Optional<Ward> findByWardName(String wardName);

    Optional<Ward> findByWardNameIgnoreCase(String wardName);
}
