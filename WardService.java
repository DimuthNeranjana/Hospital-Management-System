package com.smartcare.smartcare.service;

import com.smartcare.smartcare.entity.AdmissionStatus;
import com.smartcare.smartcare.entity.Ward;
import com.smartcare.smartcare.exception.ResourceNotFoundException;
import com.smartcare.smartcare.repository.AdmissionRepository;
import com.smartcare.smartcare.repository.WardRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WardService {

    private final WardRepository wardRepository;
    private final AdmissionRepository admissionRepository;

    public WardService(WardRepository wardRepository, AdmissionRepository admissionRepository) {
        this.wardRepository = wardRepository;
        this.admissionRepository = admissionRepository;
    }

    public List<Ward> getAllWards() {
        return wardRepository.findAll();
    }

    public Ward getWardById(Integer id) {
        return wardRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ward not found with id: " + id));
    }

    public Ward createWard(Ward ward) {
        ward.setWardName(normalizeWardName(ward.getWardName()));
        return wardRepository.save(ward);
    }

    public Ward updateWard(Integer id, Ward updated) {
        Ward existing = getWardById(id);
        existing.setWardName(normalizeWardName(updated.getWardName()));
        existing.setTotalBeds(updated.getTotalBeds());
        return wardRepository.save(existing);
    }

    private String normalizeWardName(String wardName) {
        if (wardName == null || wardName.isBlank()) {
            throw new IllegalArgumentException("wardName must not be blank");
        }
        return wardName.trim();
    }

    public void deleteWard(Integer id) {
        Ward existing = getWardById(id);
        wardRepository.delete(existing);
    }

    public long getOccupiedBeds(Integer wardId) {
        return admissionRepository.countByWard_WardIdAndAdmissionStatus(wardId, AdmissionStatus.Admitted);
    }

    public int getAvailableBeds(Integer wardId) {
        Ward ward = getWardById(wardId);
        return ward.getTotalBeds() - (int) getOccupiedBeds(wardId);
    }

    public boolean hasAvailableBed(Integer wardId) {
        return getAvailableBeds(wardId) > 0;
    }
}
