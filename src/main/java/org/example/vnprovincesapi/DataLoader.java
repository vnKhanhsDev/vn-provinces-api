package org.example.vnprovincesapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Data;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.vnprovincesapi.entity.DataLoaderMetadata;
import org.example.vnprovincesapi.entity.Province;
import org.example.vnprovincesapi.entity.Ward;
import org.example.vnprovincesapi.repository.DataLoaderMetadataRepository;
import org.example.vnprovincesapi.repository.ProvinceRepository;
import org.example.vnprovincesapi.repository.WardRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.List;
import java.util.Optional;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class DataLoader implements ApplicationRunner {

    private final ProvinceRepository provinceRepository;
    private final WardRepository wardRepository;
    private final DataLoaderMetadataRepository metadataRepository;

    @Value("${app.data.file-path:data/vietnam_address_data_V1.json}")
    private String dataFilePath;

    @Override
    public void run(@NonNull ApplicationArguments args) throws Exception {
        loadData();
    }

    private void loadData() throws IOException {
        ClassPathResource resource = new ClassPathResource(dataFilePath);
        if (!resource.exists()) {
            log.warn("Data file not found in classpath: {}", dataFilePath);
            return;
        }

        // Read file bytes and compute SHA-256 hash
        byte[] fileBytes;
        try (InputStream inputStream = resource.getInputStream()) {
            fileBytes = inputStream.readAllBytes();
        }
        String currentHash = computeSha256(fileBytes);

        // Check the latest metadata record
        Optional<DataLoaderMetadata> latestMetadata = metadataRepository.findFirstByOrderByImportTimeDesc();
        if (latestMetadata.isPresent()) {
            DataLoaderMetadata metadata = latestMetadata.get();
            if (metadata.getFilePath().equals(dataFilePath) && metadata.getFileHash().equals(currentHash)) {
                log.info("Data file unchanged (path={}, hash={}). Skipping import.", dataFilePath, currentHash);
                return;
            }
            log.info("Data file changed. Previous: path={}, hash={}. Current: path={}, hash={}",
                    metadata.getFilePath(), metadata.getFileHash(), dataFilePath, currentHash);
        } else {
            log.info("No previous import metadata found. Performing initial data load.");
        }

        // Delete existing address data
        wardRepository.deleteAll();
        provinceRepository.deleteAll();
        log.info("Cleared existing provinces and wards data.");

        // Parse JSON and import data
        ObjectMapper mapper = new ObjectMapper();
        List<ProvinceJsonDto> provinceJsonDtos = mapper.readValue(
                new String(fileBytes, StandardCharsets.UTF_8),
                new TypeReference<>() {}
        );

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
        log.info("Imported {} provinces and {} wards.", provinces.size(), wards.size());

        // Save metadata log
        DataLoaderMetadata newMetadata = DataLoaderMetadata.builder()
                .filePath(dataFilePath)
                .fileHash(currentHash)
                .importTime(LocalDateTime.now())
                .build();
        metadataRepository.save(newMetadata);
        log.info("Saved import metadata: path={}, hash={}", dataFilePath, currentHash);
    }

    private String computeSha256(byte[] data) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(data);
            return HexFormat.of().formatHex(hashBytes);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-256 algorithm not available", e);
        }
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
