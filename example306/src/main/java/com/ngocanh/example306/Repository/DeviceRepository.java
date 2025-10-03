package com.ngocanh.example306.Repository;

import com.ngocanh.example306.Model.Device;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeviceRepository extends JpaRepository<Device, Long> {
}
