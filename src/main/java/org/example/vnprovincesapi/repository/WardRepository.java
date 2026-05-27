package org.example.vnprovincesapi.repository;

import org.example.vnprovincesapi.entity.Ward;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WardRepository extends JpaRepository<Ward, String> {

    List<Ward> findByProvinceCode(String provinceCode);

}
