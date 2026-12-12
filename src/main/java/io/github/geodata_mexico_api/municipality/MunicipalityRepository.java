package io.github.geodata_mexico_api.municipality;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
public class MunicipalityRepository {

    private final JdbcClient jdbcClient;

    public MunicipalityRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    public List<MunicipalityDto> findByStateCode(String stateCode) {
        return jdbcClient.sql("""
                SELECT
                    cve_geo AS geoCode,
                    cve_ent AS stateCode,
                    cve_mun AS municipalityCode,
                    nombre AS name,
                    cabecera AS seat
                FROM municipios
                WHERE cve_ent = :stateCode
                ORDER BY cve_mun ASC
                """)
                .param("stateCode", stateCode)
                .query(MunicipalityDto.class)
                .list();
    }

    public Optional<MunicipalityDto> findByGeoCode(String geoCode) {
        return jdbcClient.sql("""
                SELECT
                    cve_geo AS geoCode,
                    cve_ent AS stateCode,
                    cve_mun AS municipalityCode,
                    nombre AS name,
                    cabecera AS seat
                FROM municipios
                WHERE cve_geo = :geoCode
                """)
                .param("geoCode", geoCode)
                .query(MunicipalityDto.class)
                .optional();
    }

    public List<MunicipalityDto> searchByNormalizedTerm(String normalizedTerm, String stateCode) {
        String pattern = "%" + normalizedTerm + "%";

        if (stateCode != null && !stateCode.isBlank()) {
            return jdbcClient.sql("""
                    SELECT cve_geo AS geoCode,
                           cve_ent AS stateCode,
                           cve_mun AS municipalityCode,
                           nombre AS name,
                           cabecera AS seat
                    FROM municipios
                    WHERE cve_ent = :stateCode
                      AND (nombre_normalizado LIKE :pattern OR cabecera_normalizada LIKE :pattern)
                    ORDER BY nombre ASC
                    LIMIT 50
                    """)
                    .param("stateCode", stateCode)
                    .param("pattern", pattern)
                    .query(MunicipalityDto.class)
                    .list();
        }

        return jdbcClient.sql("""
                SELECT cve_geo AS geoCode,
                       cve_ent AS stateCode,
                       cve_mun AS municipalityCode,
                       nombre AS name,
                       cabecera AS seat
                FROM municipios
                WHERE nombre_normalizado LIKE :pattern
                   OR cabecera_normalizada LIKE :pattern
                ORDER BY nombre ASC
                LIMIT 50
                """)
                .param("pattern", pattern)
                .query(MunicipalityDto.class)
                .list();
    }
}
