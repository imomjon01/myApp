package imomjon.uz.app.service.impl;


import imomjon.uz.app.modules.dtos.res.AttachmentRes;
import imomjon.uz.app.modules.entity.Attachment;
import imomjon.uz.app.modules.repo.AttachmentRepository;
import imomjon.uz.app.service.interfaces.AttachmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
@RequiredArgsConstructor
public class AttachmentServiceImpl implements AttachmentService {

    private final AttachmentRepository attachmentRepository;

    @Override
    public AttachmentRes getAttachment(String imageId) {
        Optional<Attachment> byId = attachmentRepository.findById(Long.parseLong(imageId));
        return byId.map(attachment -> new AttachmentRes(attachment.getContent())).orElse(new AttachmentRes(null));
    }

}
