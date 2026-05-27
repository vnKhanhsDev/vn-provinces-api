package org.example.vnprovincesapi.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "wards")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
public class Ward {

    @Id
    @Column(nullable = false, unique = true)
    @Schema(example = "00001")
    private String code;

    @Column(nullable = false)
    @Schema(example = "Phuc Xa")
    private String name;

    @Column(name = "full_name", nullable = false)
    @Schema(example = "Phuong Phuc Xa")
    private String fullName;

    @Column(name = "code_name", nullable = false)
    @Schema(example = "phuc_xa")
    private String codeName;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "province_code", nullable = false)
    private Province province;

}
