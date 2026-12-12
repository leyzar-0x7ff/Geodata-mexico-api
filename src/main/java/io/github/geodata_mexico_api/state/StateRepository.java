package io.github.geodata_mexico_api.state;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
public class StateRepository {
    private final JdbcClient jdbcClient;

    public StateRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    public List<StateDto> findAll() {
        return jdbcClient.sql("""
                SELECT cve_ent AS code, nombre AS name, abreviatura AS abbreviation
                FROM estados
                ORDER BY cve_ent ASC
                """)
                .query(StateDto.class)
                .list();
    }

    public Optional<StateDto> findByCode(String code) {
        return jdbcClient.sql("""
                SELECT cve_ent AS code, nombre AS name, abreviatura AS abbreviation
                FROM estados
                WHERE cve_ent = :code
                """)
                .param("code", code)
                .query(StateDto.class)
                .optional();
    }

    public List<StateDto> searchByNormalizedTerm(String normalizedTerm) {
        String pattern = "%" + normalizedTerm + "%";
        return jdbcClient.sql("""
                SELECT cve_ent AS code, nombre AS name, abreviatura AS abbreviation
                FROM estados
                WHERE nombre_normalizado LIKE :pattern
                    OR LOWER(abreviatura) LIKE :pattern
                ORDER BY cve_ent ASC
                """)
                .param("pattern", pattern)
                .query(StateDto.class)
                .list();
    }
}
