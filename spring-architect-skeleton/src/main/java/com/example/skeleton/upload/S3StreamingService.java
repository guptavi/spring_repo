package com.example.skeleton.upload;

import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import org.springframework.stereotype.Service;

import java.io.InputStream;

@Service
public class S3StreamingService {

    private final S3Client s3;
    private final String bucket = "my-bucket";

    public S3StreamingService(S3Client s3) {
        this.s3 = s3;
    }

    public void upload(String key, InputStream input) {
        // This is a blocking simple example. For real large files use multipart upload APIs.
        s3.putObject(b -> b.bucket(bucket).key(key), RequestBody.fromInputStream(input, -1));
    }
}
