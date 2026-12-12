package io.github.geodata_mexico_api.state;

import java.util.List;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import io.github.geodata_mexico_api.shared.ResourceNotFoundException;
import io.github.geodata_mexico_api.shared.TextNormalizer;

@Service
public class StateService {
    private final StateRepository stateRepository;

    public StateService(StateRepository stateRepository) {
        this.stateRepository = stateRepository;
    }

    @Cacheable(value = "states", key = "'all'")
    public List<StateDto> getAllStates() {
        return stateRepository.findAll();
    }

    @Cacheable(value = "states", key = "'code:' + #code")
    public StateDto getStateByCode(String code) {
        String paddedCode = code.trim().length() == 1 ? "0" + code.trim() : code.trim();
        return stateRepository.findByCode(paddedCode)
                .orElseThrow(() -> new ResourceNotFoundException("State not found with code: " + paddedCode));
    }

    @Cacheable(value = "states", key = "'search:' + T(io.github.geodata_mexico_api.shared.TextNormalizer).normalize(#query)")
    public List<StateDto> searchStates(String query) {
        String normalized = TextNormalizer.normalize(query);
        if (normalized.isEmpty()) {
            return getAllStates();
        }
        return stateRepository.searchByNormalizedTerm(normalized);
    }
}
