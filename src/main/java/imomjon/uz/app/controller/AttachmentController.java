package imomjon.uz.app.controller;

import imomjon.uz.app.modules.dtos.res.AttachmentRes;
import imomjon.uz.app.service.interfaces.AttachmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static imomjon.uz.app.utiles.ApiConstants.API_PATH;
import static imomjon.uz.app.utiles.ApiConstants.API_VERSION;

@RestController
@RequiredArgsConstructor

@RequestMapping(API_PATH + API_VERSION + "/attachment")
public class AttachmentController {
    private final AttachmentService attachmentService;

    @GetMapping("/{imageId}") //api/v1/attachment/{imageId}
    public ResponseEntity<byte[]> getAttachment(@PathVariable String imageId) {
        AttachmentRes attachmentRes = attachmentService.getAttachment(imageId);
        return ResponseEntity.ok()
                .header("Content-Type", "image/png")  // yoki "image/jpeg"
                .body(attachmentRes.getImage());
    }

}
