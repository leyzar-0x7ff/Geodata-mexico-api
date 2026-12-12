package io.github.geodata_mexico_api.state;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Entidad federativa de México")
public record StateDto(
        @Schema(description = "Clave INEGI del estado, de 2 dígitos", example = "30") String code,

        @Schema(description = "Nombre oficial del estado", example = "Veracruz de Ignacio de la Llave") String name,

        @Schema(description = "Abreviatura oficial del estado", example = "Ver.") String abbreviation) {

}
