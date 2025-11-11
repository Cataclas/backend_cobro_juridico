package com.bancoldex.abogadosexternos.infrastructure.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.*;

import java.io.IOException;
import java.net.URL;
import java.time.Duration;

/**
 * Servicio para gestión de archivos en S3.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
public class S3Service {

    @Autowired
    private S3PathService s3PathService;

    @Value("${aws.s3.bucket-name}")
    private String bucketName;

    @Value("${aws.s3.region}")
    private String region;

    @Value("${aws.access-key-id}")
    private String accessKeyId;

    @Value("${aws.secret-access-key}")
    private String secretAccessKey;

    private S3Client getS3Client() {
        AwsBasicCredentials awsCredentials = AwsBasicCredentials.create(accessKeyId, secretAccessKey);
        return S3Client.builder()
                .region(Region.of(region))
                .credentialsProvider(StaticCredentialsProvider.create(awsCredentials))
                .build();
    }

    public String subirArchivo(String rutaS3, MultipartFile archivo) {
        try (S3Client s3Client = getS3Client()) {
            PutObjectRequest putObjectRequest = PutObjectRequest.builder()
                    .bucket(bucketName)
                    .key(rutaS3)
                    .contentType(archivo.getContentType())
                    .contentLength(archivo.getSize())
                    .build();

            s3Client.putObject(putObjectRequest, RequestBody.fromBytes(archivo.getBytes()));
            
            return String.format("s3://%s/%s", bucketName, rutaS3);
            
        } catch (IOException e) {
            throw new RuntimeException("Error al subir archivo a S3: " + e.getMessage(), e);
        }
    }

    public Resource descargarArchivo(String urlS3) {
        try (S3Client s3Client = getS3Client()) {
            // Extraer bucket y key de la URL S3
            String key = urlS3.replace("s3://" + bucketName + "/", "");
            
            GetObjectRequest getObjectRequest = GetObjectRequest.builder()
                    .bucket(bucketName)
                    .key(key)
                    .build();

            // Obtener el objeto directamente y crear un recurso temporal
            software.amazon.awssdk.core.ResponseInputStream<GetObjectResponse> s3Object = 
                s3Client.getObject(getObjectRequest);
            
            // Crear un archivo temporal
            java.io.File tempFile = java.io.File.createTempFile("s3-download-", ".tmp");
            tempFile.deleteOnExit();
            
            try (java.io.FileOutputStream fos = new java.io.FileOutputStream(tempFile)) {
                s3Object.transferTo(fos);
            }
            
            return new org.springframework.core.io.FileSystemResource(tempFile);
            
        } catch (Exception e) {
            throw new RuntimeException("Error al descargar archivo de S3: " + e.getMessage(), e);
        }
    }

    public void eliminarArchivo(String urlS3) {
        try (S3Client s3Client = getS3Client()) {
            String key = urlS3.replace("s3://" + bucketName + "/", "");
            
            DeleteObjectRequest deleteObjectRequest = DeleteObjectRequest.builder()
                    .bucket(bucketName)
                    .key(key)
                    .build();

            s3Client.deleteObject(deleteObjectRequest);
            
        } catch (Exception e) {
            throw new RuntimeException("Error al eliminar archivo de S3: " + e.getMessage(), e);
        }
    }

    public boolean existeArchivo(String urlS3) {
        try (S3Client s3Client = getS3Client()) {
            String key = urlS3.replace("s3://" + bucketName + "/", "");
            
            HeadObjectRequest headObjectRequest = HeadObjectRequest.builder()
                    .bucket(bucketName)
                    .key(key)
                    .build();

            s3Client.headObject(headObjectRequest);
            return true;
            
        } catch (NoSuchKeyException e) {
            return false;
        } catch (Exception e) {
            throw new RuntimeException("Error al verificar archivo en S3: " + e.getMessage(), e);
        }
    }

    public String uploadFile(org.springframework.web.multipart.MultipartFile archivo, String idEtapaCaso) {
        try {
            String rutaS3 = s3PathService.buildS3Path(idEtapaCaso, archivo.getOriginalFilename());
            return subirArchivo(rutaS3, archivo);
        } catch (Exception e) {
            throw new RuntimeException("Error al subir archivo: " + e.getMessage(), e);
        }
    }

    public String calculateFileHash(org.springframework.web.multipart.MultipartFile archivo) {
        try {
            java.security.MessageDigest md = java.security.MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(archivo.getBytes());
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (Exception e) {
            throw new RuntimeException("Error calculando hash: " + e.getMessage(), e);
        }
    }

    public org.springframework.core.io.Resource downloadFile(String urlS3) {
        return descargarArchivo(urlS3);
    }
}