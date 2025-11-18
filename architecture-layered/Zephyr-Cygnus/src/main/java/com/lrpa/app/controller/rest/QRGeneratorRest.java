package com.lrpa.app.controller.rest;

import com.google.zxing.WriterException;
import com.lrpa.app.domain.service.qr.QRGeneratorService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author ROMULO
 * @package com.lrpa.app.controller
 * @license Lrpa, zephyr cygnus
 * @since 21/9/2023
 */
@RestController
@RequestMapping(path = "v1/api/qrcode")
@RequiredArgsConstructor
public class QRGeneratorRest {
    private final QRGeneratorService qrGeneratorService;

    @GetMapping(value = "/", produces = MediaType.IMAGE_PNG_VALUE)
    public ResponseEntity<Resource> getQrCode(@RequestParam String text,
                                       @RequestParam(defaultValue = "1230") int width, //650
                                       @RequestParam(defaultValue = "1230") int height) throws WriterException {
        ResponseEntity<Resource> resource = qrGeneratorService.generateQrCodeImage(text, width, height);
        return new ResponseEntity<>(resource.getBody(),resource.getHeaders(),resource.getStatusCode());
    }

}
