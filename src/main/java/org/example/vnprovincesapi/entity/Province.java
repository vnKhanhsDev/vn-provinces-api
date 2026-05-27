package org.example.vnprovincesapi.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Set;

@Entity
@Table(name = "provinces")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
public class Province {

    @Id
    @Column(nullable = false, unique = true)
    @Schema(example = "01")
    private String code;

    @Column(nullable = false, unique = true)
    @Schema(example = "Ha Noi")
    private String name;

    @Column(name = "full_name", nullable = false, unique = true)
    @Schema(example = "Thanh pho Ha Noi")
    private String fullName;

    @Column(name = "code_name", nullable = false, unique = true)
    @Schema(example = "ha_noi")
    private String codeName;

    @JsonIgnore
    @OneToMany(mappedBy = "province", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Ward> wards;

}
