package io.github.geodata_mexico_api.municipality;

import java.util.List;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import io.github.geodata_mexico_api.shared.ResourceNotFoundException;
import io.github.geodata_mexico_api.shared.TextNormalizer;
import io.github.geodata_mexico_api.state.StateService;

@Service
public class MunicipalityService {

    private final MunicipalityRepository municipalityRepository;
    private final StateService stateService;

    public MunicipalityService(MunicipalityRepository municipalityRepository, StateService stateService) {
        this.municipalityRepository = municipalityRepository;
        this.stateService = stateService;
    }

    @Cacheable(value = "municipalitiesByState", key = "#stateCode")
    public List<MunicipalityDto> getMunicipalitiesByState(String stateCode) {
        String normalizedStateCode = padStateCode(stateCode);
        stateService.getStateByCode(normalizedStateCode);
        return municipalityRepository.findByStateCode(normalizedStateCode);
    }

    @Cacheable(value = "municipalityByGeoCode", key = "#geoCode")
    public MunicipalityDto getMuncipalityByGeoCode(String geoCode) {
        String normalizedGeoCode = geoCode.trim();
        return municipalityRepository.findByGeoCode(normalizedGeoCode)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Municipality not found with geocode " + normalizedGeoCode));
    }

    public List<MunicipalityDto> searchMunicipalities(String query, String stateCode) {
        String normalizedQuery = TextNormalizer.normalize(query);
        if (normalizedQuery.isEmpty()) {
            return List.of();
        }
        String normalizedStateCode = (stateCode != null && !stateCode.isBlank())
                ? padStateCode(stateCode)
                : null;
        return municipalityRepository.searchByNormalizedTerm(normalizedQuery, normalizedStateCode);
    }

    private String padStateCode(String code) {
        String trimmed = code.trim();
        return trimmed.length() == 1 ? "0" + trimmed : trimmed;
    }
}
