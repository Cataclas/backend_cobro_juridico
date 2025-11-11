package com.bancoldex.abogadosexternos.infrastructure.persistence;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class S3PathQueryRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public S3PathData getS3PathData(String idEtapaCaso) {
        String sql = """
            SELECT c.grupo, a.nombre_accion, c.num_caso, e.nombre_etapa
            FROM etapas_casos ec
            JOIN casos c ON ec.id_caso = c.id_caso
            JOIN acciones a ON c.id_accion = a.id_accion
            JOIN etapas_tipo_proceso etp ON ec.id_etapas_tipo_proceso = etp.id_etapas_tipo_proceso
            JOIN etapas e ON etp.id_etapa = e.id_etapa
            WHERE ec.id_etapa_caso = ?
            """;

        return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> new S3PathData(
            rs.getString("grupo"),
            rs.getString("nombre_accion"),
            rs.getLong("num_caso"),
            rs.getString("nombre_etapa")
        ), idEtapaCaso);
    }

    public static class S3PathData {
        public final String grupo;
        public final String nombreAccion;
        public final Long numCaso;
        public final String nombreEtapa;

        public S3PathData(String grupo, String nombreAccion, Long numCaso, String nombreEtapa) {
            this.grupo = grupo;
            this.nombreAccion = nombreAccion;
            this.numCaso = numCaso;
            this.nombreEtapa = nombreEtapa;
        }
    }
}