package org.example.vnprovincesapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Data;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.example.vnprovincesapi.entity.Province;
import org.example.vnprovincesapi.entity.Ward;
import org.example.vnprovincesapi.repository.ProvinceRepository;
import org.example.vnprovincesapi.repository.WardRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.beans.factory.annotation.Value;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Configuration
@RequiredArgsConstructor
public class DataLoader implements ApplicationRunner {

    private static final String DATA_FILE_PATH = "data/vietnam_address_data_V1.json";

    private final ProvinceRepository provinceRepository;
    private final WardRepository wardRepository;

    @Value("${app.data.reload-enabled:false}")
    private boolean reloadEnabled;

    @Override
    public void run(@NonNull ApplicationArguments args) throws Exception {
        loadData();
    }

    private void loadData() throws IOException {
        if (reloadEnabled) {
            wardRepository.deleteAll();
            provinceRepository.deleteAll();
        } else if (provinceRepository.count() > 0) {
            return;
        }

        ObjectMapper mapper = new ObjectMapper();

        ClassPathResource resource = new ClassPathResource(DATA_FILE_PATH);
        List<ProvinceJsonDto> provinceJsonDtos;
        try (InputStream inputStream = resource.getInputStream()) {
            provinceJsonDtos = mapper.readValue(inputStream, new TypeReference<>() {});
        }

        List<Province> provinces = new ArrayList<>();
        List<Ward> wards = new ArrayList<>();

        for (ProvinceJsonDto provinceJsonDto : provinceJsonDtos) {
            Province province = Province.builder()
                    .code(provinceJsonDto.getCode())
                    .name(provinceJsonDto.getName())
                    .fullName(provinceJsonDto.getFullName())
                    .codeName(provinceJsonDto.getCodeName())
                    .build();
            provinces.add(province);

            for (WardJsonDto wardJsonDto : provinceJsonDto.getWards()) {
                Ward ward = Ward.builder()
                        .code(wardJsonDto.getCode())
                        .name(wardJsonDto.getName())
                        .fullName(wardJsonDto.getFullName())
                        .codeName(wardJsonDto.getCodeName())
                        .province(province)
                        .build();
                wards.add(ward);
            }
        }

        provinceRepository.saveAll(provinces);
        wardRepository.saveAll(wards);
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    static class ProvinceJsonDto {
        private String code;
        private String name;
        private String fullName;
        private String codeName;
        private List<WardJsonDto> wards = new ArrayList<>();
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    static class WardJsonDto {
        private String code;
        private String name;
        private String fullName;
        private String codeName;
    }

}
