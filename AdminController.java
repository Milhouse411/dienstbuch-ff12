package de.ff12.dienstbuch.controller;

import de.ff12.dienstbuch.config.WebDavProperties;
import de.ff12.dienstbuch.service.DatenService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final DatenService datenService;
    private final WebDavProperties config;

    private boolean isAuthorized(String pin) {
        return pin != null && pin.equals(config.getAdminPin());
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "ok");
    }

    @PostMapping("/sync/download")
    public ResponseEntity<?> syncDownload(@RequestParam String pin) {
        if (!isAuthorized(pin)) return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Ungültige PIN");
        try {
            datenService.syncDownload();
            return ResponseEntity.ok(datenService.getDaten());
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body("Download fehlgeschlagen: " + e.getMessage());
        }
    }

    @PostMapping("/sync/upload")
    public ResponseEntity<?> syncUpload(@RequestParam String pin) {
        if (!isAuthorized(pin)) return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Ungültige PIN");
        try {
            datenService.syncUpload();
            return ResponseEntity.ok("Upload erfolgreich");
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body("Upload fehlgeschlagen: " + e.getMessage());
        }
    }

    @GetMapping("/data")
    public ResponseEntity<?> getData(@RequestParam String pin) {
        if (!isAuthorized(pin)) return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Ungültige PIN");
        return ResponseEntity.ok(datenService.getDaten());
    }
}
