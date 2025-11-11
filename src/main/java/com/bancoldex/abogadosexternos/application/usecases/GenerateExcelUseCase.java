package com.bancoldex.abogadosexternos.application.usecases;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import com.bancoldex.abogadosexternos.application.dtos.ExportCasoDTO;
import com.bancoldex.abogadosexternos.application.dtos.ExportCasosFilterDTO;

@Service
public class GenerateExcelUseCase {
    
    private final ExportCasosUseCase exportCasosUseCase;
    
    public GenerateExcelUseCase(ExportCasosUseCase exportCasosUseCase) {
        this.exportCasosUseCase = exportCasosUseCase;
    }
    
    public byte[] execute(ExportCasosFilterDTO filters) throws IOException {
        List<ExportCasoDTO> casos = exportCasosUseCase.execute(filters);
        
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Casos");
            
            // Crear headers
            createHeaders(sheet, casos);
            
            // Crear filas de datos
            createDataRows(sheet, casos);
            
            // Auto-ajustar columnas
            for (int i = 0; i < getColumnCount(casos); i++) {
                sheet.autoSizeColumn(i);
            }
            
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            workbook.write(outputStream);
            return outputStream.toByteArray();
        }
    }
    
    private void createHeaders(Sheet sheet, List<ExportCasoDTO> casos) {
        Row headerRow = sheet.createRow(0);
        int colIndex = 0;
        
        // Headers dinámicos desde DTO
        List<String> headers = getHeadersFromDTO();
        for (String header : headers) {
            headerRow.createCell(colIndex++).setCellValue(header);
        }
        
        // Headers de campos dinámicos
        if (!casos.isEmpty() && casos.get(0).getCamposDinamicos() != null) {
            for (String campo : casos.get(0).getCamposDinamicos().keySet()) {
                headerRow.createCell(colIndex++).setCellValue(campo.toUpperCase());
            }
        }
    }
    
    private void createDataRows(Sheet sheet, List<ExportCasoDTO> casos) {
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        
        for (int i = 0; i < casos.size(); i++) {
            Row row = sheet.createRow(i + 1);
            ExportCasoDTO caso = casos.get(i);
            int colIndex = 0;
            
            // Datos dinámicos desde DTO
            Map<String, Object> fieldValues = getFieldValuesFromDTO(caso, dateFormatter);
            for (Object value : fieldValues.values()) {
                setCellValue(row, colIndex++, value);
            }
            
            // Campos dinámicos
            if (caso.getCamposDinamicos() != null) {
                for (Object value : caso.getCamposDinamicos().values()) {
                    setCellValue(row, colIndex++, value);
                }
            }
        }
    }
    
    private void setCellValue(Row row, int colIndex, Object value) {
        Cell cell = row.createCell(colIndex);
        if (value != null) {
            if (value instanceof Number) {
                cell.setCellValue(((Number) value).doubleValue());
            } else {
                cell.setCellValue(value.toString());
            }
        }
    }
    
    private int getColumnCount(List<ExportCasoDTO> casos) {
        int fixedColumns = getHeadersFromDTO().size();
        if (!casos.isEmpty() && casos.get(0).getCamposDinamicos() != null) {
            return fixedColumns + casos.get(0).getCamposDinamicos().size();
        }
        return fixedColumns;
    }
    
    private List<String> getHeadersFromDTO() {
        List<String> headers = new ArrayList<>();
        Field[] fields = ExportCasoDTO.class.getDeclaredFields();
        
        for (Field field : fields) {
            if (!"camposDinamicos".equals(field.getName())) {
                headers.add(field.getName().toUpperCase());
            }
        }
        return headers;
    }
    
    private Map<String, Object> getFieldValuesFromDTO(ExportCasoDTO caso, DateTimeFormatter dateFormatter) {
        Map<String, Object> values = new LinkedHashMap<>();
        Field[] fields = ExportCasoDTO.class.getDeclaredFields();
        
        for (Field field : fields) {
            if (!"camposDinamicos".equals(field.getName())) {
                try {
                    field.setAccessible(true);
                    Object value = field.get(caso);
                    
                    if (value instanceof LocalDate) {
                        value = ((LocalDate) value).format(dateFormatter);
                    }
                    
                    values.put(field.getName(), value);
                } catch (IllegalAccessException e) {
                    values.put(field.getName(), null);
                }
            }
        }
        return values;
    }
}