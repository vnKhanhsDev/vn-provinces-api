package org.example.vnprovincesapi.repository;

import org.example.vnprovincesapi.entity.Province;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProvinceRepository extends JpaRepository<Province, String> {

    Optional<Province> findByCode(String code);
    Optional<Province> findByCodeName(String codeName);

}
