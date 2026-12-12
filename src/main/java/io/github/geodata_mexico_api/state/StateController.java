package io.github.geodata_mexico_api.state;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;

@RestController
@RequestMapping("/api/v1/states")
@Valid
@Tag(name = "Estados", description = "Consulta de las entidades federativas de México")
public class StateController {

    private final StateService stateService;

    public StateController(StateService stateService) {
        this.stateService = stateService;
    }

    @GetMapping
    @Operation(summary = "Listar o buscar estados", description = "Devuelve los 32 estados. Si se indica una búsqueda, filtra por nombre o abreviatura")
    public List<StateDto> getStates(
            @Parameter(description = "Nombre o abreviatura del estado. Opcional; no distingue acentos ni mayúsculas", example = "veracruz") @RequestParam(name = "busqueda", required = false) String q) {
        return (q == null || q.isBlank())
                ? stateService.getAllStates()
                : stateService.searchStates(q);
    }

    @GetMapping("/{claveEstado}")
    @Operation(summary = "Obtener un estado por su clave", description = "Devuelve un estado a partir de su clave INEGI de 2 dígitos (de 01 a 32)")
    public StateDto getStateByCode(
            @Parameter(description = "Clave INEGI del estado, de 2 dígitos", example = "30") @PathVariable("claveEstado") @Pattern(regexp = "^\\d{1,2}$", message = "La clave del estado debe tener 1 o 2 dígitos") String code) {
        return stateService.getStateByCode(code);
    }
}
