package com.venturebiz.sharecards.util;

import java.io.IOException;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import lombok.RequiredArgsConstructor;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.DeleteObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

@Service
@RequiredArgsConstructor
public class S3Service {

    private final S3Client s3Client;

    @Value("${aws.s3.bucket-name}")
    private String bucketName;

    // ✅ Upload File
    public String uploadFile(MultipartFile file, String folderName, Long userId) {

        try {
            // ✅ Validate file
            if (file == null || file.isEmpty()) {
                throw new RuntimeException("File is empty");
            }

            // ✅ Extract extension safely
            String originalName = file.getOriginalFilename();
            String extension = "";

            if (originalName != null && originalName.contains(".")) {
                extension = originalName.substring(originalName.lastIndexOf("."));
            }

            // ✅ Generate unique filename
            String fileName = UUID.randomUUID() + extension;

            // ✅ Create S3 key
            String s3Key = folderName + "/" + userId + "/" + fileName;

            // ✅ Upload request
            PutObjectRequest request = PutObjectRequest.builder()
                    .bucket(bucketName)
                    .key(s3Key)
                    .contentType(file.getContentType())
                    .build();

            s3Client.putObject(request, RequestBody.fromBytes(file.getBytes()));

            // ✅ Return full URL
            return "https://" + bucketName + ".s3.amazonaws.com/" + s3Key;

        } catch (IOException e) {
            throw new RuntimeException("File processing failed: " + e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException("S3 upload failed: " + e.getMessage());
        }
    }

    // ✅ Delete File
    public void deleteFile(String fileUrl) {
        try {
            if (fileUrl == null || fileUrl.isEmpty()) return;

            String key = extractKeyFromUrl(fileUrl);

            DeleteObjectRequest request = DeleteObjectRequest.builder()
                    .bucket(bucketName)
                    .key(key)
                    .build();

            s3Client.deleteObject(request);

        } catch (Exception e) {
            throw new RuntimeException("S3 delete failed: " + e.getMessage());
        }
    }

    // ✅ Extract S3 key from URL
    private String extractKeyFromUrl(String url) {
        return url.substring(url.indexOf(".com/") + 5);
    }
}