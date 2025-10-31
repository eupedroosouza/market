package io.github.eupedroosouza.market.controller.content;

import io.github.eupedroosouza.market.service.UploadService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("upload")
@RequiredArgsConstructor
public class UploadController {

    private final UploadService uploadService;

    @GetMapping("/image/{path}")
    public ResponseEntity<Resource> getImage(@PathVariable String path) {
        try {
            Resource resource = uploadService.getImage(path);
            if (!resource.exists()) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok()
                    .contentType(uploadService.getMediaTypeFromName(path))
                    .body(resource);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }

    }

    @PostMapping("/image")
    public ResponseEntity<String> uploadImage(@RequestParam("file") MultipartFile file) {
        try {
            return ResponseEntity.ok(uploadService.saveImage(file));
        } catch (Exception e) {
            e.printStackTrace(System.err);
            return ResponseEntity.internalServerError().build();
        }
    }

}
