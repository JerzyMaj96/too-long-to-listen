package com.jerzymaj.uploadservice.controller;


import com.jerzymaj.uploadservice.dto.UploadResult;
import com.jerzymaj.uploadservice.service.UploadService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/too-long-to-listen/api/v1/upload")
@RequiredArgsConstructor
@Slf4j
public class UploadController {

    public final UploadService uploadService;

    @PostMapping
    public ResponseEntity<UploadResult> uploadFile(@AuthenticationPrincipal Jwt jwt, MultipartFile file) {

        log.info("Upload by user {} ({})", jwt.getSubject(), jwt.getClaimAsString("email"));

        UploadResult result = uploadService.uploadFile(file);

        return ResponseEntity.ok(result);
    }
}
