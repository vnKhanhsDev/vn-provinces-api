package org.example.vnprovincesapi.repository;

import org.example.vnprovincesapi.entity.DataLoaderMetadata;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DataLoaderMetadataRepository extends JpaRepository<DataLoaderMetadata, Long> {

    Optional<DataLoaderMetadata> findFirstByOrderByImportTimeDesc();

}
