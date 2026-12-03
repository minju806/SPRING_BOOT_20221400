package com.example.demo.model.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;

import com.example.demo.model.dto.Notification;
import com.example.demo.model.dto.SeatMessage;

@Component // [12주차 단계 3] 트랜잭션 커밋 후 실시간 메시지 전송
public class RealtimeNotifier {

    @Autowired
    private SimpMessagingTemplate messagingTemplate; // 브로커로 메시지를 보내는 도구(스프링 지원)

    @TransactionalEventListener // 기본 = AFTER_COMMIT : 커밋 성공 시에만 전송 (롤백 시 미전송)
    public void sendSeats(SeatMessage message) {
        messagingTemplate.convertAndSend("/topic/seats", message); // /topic/seats 구독자 전체에게 전송
    }

    @TransactionalEventListener // [12주차 단계 4]: 개인 알림도 커밋 뒤에
    public void sendNotification(Notification notification) {
        messagingTemplate.convertAndSendToUser(notification.to(), "/queue/notifications", notification); // 해당 사용자에게만 전송
    }
}