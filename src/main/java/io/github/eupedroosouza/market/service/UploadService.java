package io.github.eupedroosouza.market.service;

import io.github.eupedroosouza.market.configuration.ApplicationConfiguration;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Objects;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UploadService {

    private final ApplicationConfiguration applicationConfiguration;

    public Resource getImage(String name) throws MalformedURLException {
        Path path = applicationConfiguration.getUploadDirectory().resolve(name).toAbsolutePath().normalize();
        return new UrlResource(path.toUri());
    }

    public MediaType getMediaTypeFromName(String name) {
        String extension = name.substring(name.lastIndexOf(".") + 1);
        if (extension.equals("jpg") || extension.equals("jpeg")) {
            return MediaType.IMAGE_JPEG;
        } else if (extension.equals("png")) {
            return MediaType.IMAGE_PNG;
        } else throw new IllegalArgumentException("Only JPEG or PNG images are allowed");
    }

    public void deleteImage(String name) throws IOException {
        Path path = applicationConfiguration.getUploadDirectory().resolve(name).toAbsolutePath().normalize();
        Files.deleteIfExists(path);
    }

    public String saveImage(MultipartFile file) throws IOException {
        String id = UUID.randomUUID().toString();
        String originalName = Objects.requireNonNull(file.getOriginalFilename(), "file.getOriginalFilename() returned null");
        String contentType = Objects.requireNonNull(file.getContentType(), "file.getContentType() returned null");
        String extension = originalName.substring(originalName.lastIndexOf(".") + 1);
        if (!extension.equals("jpg") && !extension.equals("jpeg") && !extension.equals("png")) {
            throw new IllegalArgumentException("Only JPEG or PNG images are allowed");
        }
        if (!contentType.equals(MediaType.IMAGE_JPEG_VALUE) && !contentType.equals(MediaType.IMAGE_PNG_VALUE)) {
            throw new IllegalArgumentException("Only JPEG or PNG images are allowed");
        }
        String name = String.format("%s.%s", id, extension);
        Path path = applicationConfiguration.getUploadDirectory().resolve(name).toAbsolutePath().normalize();
        if (!Files.exists(path.getParent())) {
            Files.createDirectories(path.getParent());
        }
        Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
        return name;

    }

}
