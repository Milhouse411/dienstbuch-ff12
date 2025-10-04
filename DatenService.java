package de.ff12.dienstbuch.service;

import de.ff12.dienstbuch.model.DatenWrapper;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
@RequiredArgsConstructor
public class DatenService {

    private final WebDavSyncService webDavSyncService;

    @Getter
    private DatenWrapper daten = new DatenWrapper();

    public void syncDownload() throws IOException {
        this.daten = webDavSyncService.fetch();
        if (this.daten == null) {
            this.daten = new DatenWrapper();
        }
    }

    public void syncUpload() throws IOException {
        webDavSyncService.push(this.daten);
    }
}
