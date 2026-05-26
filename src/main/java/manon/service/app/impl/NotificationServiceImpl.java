package manon.service.app.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import manon.app.Cfg;
import manon.service.app.NotificationService;
import manon.util.Tools;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationServiceImpl implements NotificationService {

    private final Cfg cfg;

    private final JavaMailSender mailSender;

    @Override
    @Async
    public void notifyBatchExecution(String batchName, String status) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
