package org.example.vnprovincesapi;

import lombok.RequiredArgsConstructor;
import org.example.vnprovincesapi.common.ApiResponse;
import org.example.vnprovincesapi.common.AppException;
import org.example.vnprovincesapi.common.ErrorCode;
import org.example.vnprovincesapi.entity.Province;
import org.example.vnprovincesapi.entity.Ward;
import org.example.vnprovincesapi.repository.ProvinceRepository;
import org.example.vnprovincesapi.repository.WardRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final ProvinceRepository provinceRepository;
    private final WardRepository wardRepository;

    /**
     * Lấy danh sách tất cả tỉnh/thành phố.
     */
    public ResponseEntity<ApiResponse<List<Province>>> getAllProvinces() {
        var provinces = provinceRepository.findAll();
        if (provinces.isEmpty()) {
            throw new AppException(ErrorCode.PROVINCE_NOT_FOUND);
        }
        return ResponseEntity.ok(ApiResponse.success(provinces));
    }

    /**
     * Lấy chi tiết tỉnh/thành phố theo mã code.
     */
    public ResponseEntity<ApiResponse<Province>> getProvinceByCode(String code) {
        var province = provinceRepository.findById(code)
                .orElseThrow(() -> new AppException(ErrorCode.PROVINCE_NOT_FOUND));

        return ResponseEntity.ok(ApiResponse.success(province));
    }

    /**
     * Lấy chi tiết tỉnh/thành phố theo code name.
     */
    public ResponseEntity<ApiResponse<Province>> getProvinceByCodeName(String codeName) {
        var province = provinceRepository.findByCodeName(codeName)
                .orElseThrow(() -> new AppException(ErrorCode.PROVINCE_NOT_FOUND));

        return ResponseEntity.ok(ApiResponse.success(province));
    }

    /**
     * Lấy danh sách phường/xã theo mã tỉnh/thành phố.
     */
    public ResponseEntity<ApiResponse<List<Ward>>> getWardsByProvinceCode(String code) {
        var wards = wardRepository.findByProvinceCode(code);
        if (wards.isEmpty()) {
            throw new AppException(ErrorCode.WARD_NOT_FOUND);
        }
        return ResponseEntity.ok(ApiResponse.success(wards));
    }

}
