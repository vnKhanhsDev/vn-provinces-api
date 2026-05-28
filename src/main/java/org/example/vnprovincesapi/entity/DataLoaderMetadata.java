package org.example.vnprovincesapi.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "data_loader_metadata")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
public class DataLoaderMetadata {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "file_path", nullable = false)
    private String filePath;

    @Column(name = "file_hash", nullable = false)
    private String fileHash;

    @Column(name = "import_time", nullable = false)
    private LocalDateTime importTime;

}
