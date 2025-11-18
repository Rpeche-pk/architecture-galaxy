package com.lrpa.app.persistance.repository;

import com.lrpa.app.persistance.entity.ChatBot;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChatBotRepository extends JpaRepository<ChatBot,Long> {
}
