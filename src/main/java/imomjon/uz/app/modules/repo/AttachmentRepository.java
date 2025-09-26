package imomjon.uz.app.modules.repo;

import imomjon.uz.app.modules.entity.Attachment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AttachmentRepository extends JpaRepository<Attachment, Long> {
}