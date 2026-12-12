package io.github.geodata_mexico_api.municipality;

import io.swagger.v3.oas.annotations.media.Schema;

public record MunicipalityDto(

        @Schema(description = "Clave geoestadística del municipio, de 5 dígitos (CVEGEO)", example = "30118") String geoCode,

        @Schema(description = "Clave INEGI del estado al que pertenece, de 2 dígitos", example = "30") String stateCode,

        @Schema(description = "Clave INEGI del municipio dentro del estado, de 3 dígitos", example = "118") String municipalityCode,

        @Schema(description = "Nombre oficial del municipio", example = "Orizaba") String name,

        @Schema(description = "Nombre de la cabecera municipal (localidad principal)", example = "Orizaba") String seat) {

}
