-- Tabla para notificaciones programadas
CREATE TABLE notificaciones_programadas (
    id_notificacion VARCHAR2(36) PRIMARY KEY,
    id_etapa_caso VARCHAR2(36) NOT NULL,
    id_notificacion_param VARCHAR2(36) NOT NULL,
    fecha_programada TIMESTAMP NOT NULL,
    enviado CHAR(1) DEFAULT 'N' CHECK (enviado IN ('S', 'N')),
    fecha_envio TIMESTAMP,
    intentos NUMBER(2) DEFAULT 0,
    fec_creacion TIMESTAMP DEFAULT SYSTIMESTAMP NOT NULL,
    usuario_creacion VARCHAR2(50) DEFAULT 'SYSTEM',
    activo CHAR(1) DEFAULT 'S' CHECK (activo IN ('S', 'N')),
    -- Claves foráneas
    FOREIGN KEY (id_etapa_caso) REFERENCES etapas_casos (id_etapa_caso),
    FOREIGN KEY (id_notificacion_param) REFERENCES notificaciones_param (id_notificacion_param)
);

-- Índices para optimizar consultas
CREATE INDEX idx_notif_prog_fecha_enviado ON notificaciones_programadas (fecha_programada, enviado, activo);
CREATE INDEX idx_notif_prog_etapa_caso ON notificaciones_programadas (id_etapa_caso);

-- Comentarios
COMMENT ON TABLE notificaciones_programadas IS 'Tabla para almacenar notificaciones programadas del sistema';
COMMENT ON COLUMN notificaciones_programadas.fecha_programada IS 'Fecha y hora programada para envío de la notificación';
COMMENT ON COLUMN notificaciones_programadas.enviado IS 'Indica si la notificación fue enviada (S/N)';
COMMENT ON COLUMN notificaciones_programadas.intentos IS 'Número de intentos de envío realizados';