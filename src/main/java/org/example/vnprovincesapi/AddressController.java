package org.example.vnprovincesapi;

import lombok.RequiredArgsConstructor;
import org.example.vnprovincesapi.common.ApiResponse;
import org.example.vnprovincesapi.entity.Province;
import org.example.vnprovincesapi.entity.Ward;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/address")
@RequiredArgsConstructor
@Tag(name = "Address", description = "Vietnam provinces and wards lookup")
public class AddressController {

    private final AddressService addressService;

    @GetMapping("/provinces")
        @Operation(summary = "Get all provinces")
                @ApiResponses({
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Success",
                            content = @Content(
                                schema = @Schema(implementation = org.example.vnprovincesapi.common.ApiResponse.class),
                                examples = @ExampleObject(
                                    name = "Success",
                                    value = "{\"success\":true,\"httpStatus\":\"OK\",\"data\":[{\"code\":\"01\",\"name\":\"Ha Noi\",\"fullName\":\"Thanh pho Ha Noi\",\"codeName\":\"ha_noi\"}]}"
                                )
                            )),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "No provinces found",
                            content = @Content(
                                schema = @Schema(implementation = org.example.vnprovincesapi.common.ApiResponse.class),
                                examples = @ExampleObject(
                                    name = "NotFound",
                                    value = "{\"success\":false,\"codeName\":\"PROVINCE_NOT_FOUND\",\"httpStatus\":\"NOT_FOUND\",\"message\":\"Province not found\"}"
                                )
                            ))
            })
    public ResponseEntity<ApiResponse<List<Province>>> getAllProvinces() {
        return addressService.getAllProvinces();
    }

    @GetMapping(value = "/province", params = "code")
        @Operation(summary = "Get province by code")
                @ApiResponses({
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Success",
                            content = @Content(
                                schema = @Schema(implementation = org.example.vnprovincesapi.common.ApiResponse.class),
                                examples = @ExampleObject(
                                    name = "Success",
                                    value = "{\"success\":true,\"httpStatus\":\"OK\",\"data\":{\"code\":\"01\",\"name\":\"Ha Noi\",\"fullName\":\"Thanh pho Ha Noi\",\"codeName\":\"ha_noi\"}}"
                                )
                            )),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Province not found",
                            content = @Content(
                                schema = @Schema(implementation = org.example.vnprovincesapi.common.ApiResponse.class),
                                examples = @ExampleObject(
                                    name = "NotFound",
                                    value = "{\"success\":false,\"codeName\":\"PROVINCE_NOT_FOUND\",\"httpStatus\":\"NOT_FOUND\",\"message\":\"Province not found\"}"
                                )
                            ))
            })
    public ResponseEntity<ApiResponse<Province>> getProvinceByCode(
            @Parameter(description = "Province code", required = true) @RequestParam String code) {
        return addressService.getProvinceByCode(code);
    }

    @GetMapping(value = "/province", params = "codeName")
        @Operation(summary = "Get province by code name")
                @ApiResponses({
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Success",
                            content = @Content(
                                schema = @Schema(implementation = org.example.vnprovincesapi.common.ApiResponse.class),
                                examples = @ExampleObject(
                                    name = "Success",
                                    value = "{\"success\":true,\"httpStatus\":\"OK\",\"data\":{\"code\":\"01\",\"name\":\"Ha Noi\",\"fullName\":\"Thanh pho Ha Noi\",\"codeName\":\"ha_noi\"}}"
                                )
                            )),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Province not found",
                            content = @Content(
                                schema = @Schema(implementation = org.example.vnprovincesapi.common.ApiResponse.class),
                                examples = @ExampleObject(
                                    name = "NotFound",
                                    value = "{\"success\":false,\"codeName\":\"PROVINCE_NOT_FOUND\",\"httpStatus\":\"NOT_FOUND\",\"message\":\"Province not found\"}"
                                )
                            ))
            })
    public ResponseEntity<ApiResponse<Province>> getProvinceByCodeName(
            @Parameter(description = "Province code name", required = true) @RequestParam String codeName) {
        return addressService.getProvinceByCodeName(codeName);
    }

    @GetMapping("/wards")
        @Operation(summary = "Get wards by province code")
                @ApiResponses({
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Success",
                            content = @Content(
                                schema = @Schema(implementation = org.example.vnprovincesapi.common.ApiResponse.class),
                                examples = @ExampleObject(
                                    name = "Success",
                                    value = "{\"success\":true,\"httpStatus\":\"OK\",\"data\":[{\"code\":\"00001\",\"name\":\"Phuc Xa\",\"fullName\":\"Phuong Phuc Xa\",\"codeName\":\"phuc_xa\"}]}"
                                )
                            )),
                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Wards not found",
                            content = @Content(
                                schema = @Schema(implementation = org.example.vnprovincesapi.common.ApiResponse.class),
                                examples = @ExampleObject(
                                    name = "NotFound",
                                    value = "{\"success\":false,\"codeName\":\"WARD_NOT_FOUND\",\"httpStatus\":\"NOT_FOUND\",\"message\":\"Ward not found\"}"
                                )
                            ))
            })
    public ResponseEntity<ApiResponse<List<Ward>>> getWardsByProvinceCode(
            @Parameter(description = "Province code", required = true) @RequestParam String code) {
        return addressService.getWardsByProvinceCode(code);
    }

}
