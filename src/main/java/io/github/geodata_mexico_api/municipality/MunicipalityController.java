package io.github.geodata_mexico_api.municipality;

import java.util.List;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@RestController
@RequestMapping("/api/v1")
@Validated
@Tag(name = "Municipios", description = "Consulta de los municipios y alcaldías de México")
public class MunicipalityController {

    private final MunicipalityService municipalityService;

    public MunicipalityController(MunicipalityService municipalityService) {
        this.municipalityService = municipalityService;
    }

    @GetMapping("/states/{claveEstado}/municipalities")
    @Operation(summary = "Listar los municipios de un estado", description = "Devuelve todos los municipios que pertenecen al estado indicado por su clave de 2 dígitos")
    public List<MunicipalityDto> getMunicipalitiesByState(
            @Parameter(description = "Clave INEGI del estado, de 2 dígitos", example = "30") @PathVariable("claveEstado") @Pattern(regexp = "^\\d{1,2}$", message = "La clave del estado debe tener 1 o 2 dígitos") String code) {
        return municipalityService.getMunicipalitiesByState(code);
    }

    @GetMapping("/municipalities/{claveMunicipio}")
    @Operation(summary = "Obtener un municipio por su clave", description = "Devuelve un municipio a partir de su clave geoestadística INEGI de 5 dígitos (2 del estado + 3 del municipio)")
    public MunicipalityDto getMunicipalityByGeoCode(
            @Parameter(description = "Clave geoestadística del municipio, de 5 dígitos", example = "30118") @PathVariable("claveMunicipio") @Pattern(regexp = "^\\d{5}$", message = "La clave del municipio debe tener exactamente 5 dígitos") String geoCode) {
        return municipalityService.getMuncipalityByGeoCode(geoCode);
    }

    @GetMapping("/municipalities")
    @Operation(summary = "Buscar municipios o cabeceras municipales", description = "Busca por el nombre del municipio o de su cabecera municipal. No distingue acentos ni mayúsculas y devuelve máximo 50 resultados")
    public List<MunicipalityDto> searchMunicipalities(
            @Parameter(description = "Nombre del municipio o de su cabecera. Mínimo 2 caracteres", example = "villahermosa") @RequestParam("busqueda") @Size(min = 2, max = 80, message = "La búsqueda debe tener entre 2 y 80 caracteres") String q,

            @Parameter(description = "Clave INEGI del estado para limitar la búsqueda. Opcional", example = "27") @RequestParam(name = "claveEstado", required = false) @Pattern(regexp = "^\\d{1,2}$", message = "La clave del estado debe tener 1 o 2 dígitos") String stateCode) {
        return municipalityService.searchMunicipalities(q, stateCode);
    }
}
