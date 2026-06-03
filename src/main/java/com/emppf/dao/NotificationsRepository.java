package com.emppf.dao;

import com.emppf.model.Notifications;
import com.emppf.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import javax.management.Notification;
import java.util.List;


public interface NotificationsRepository extends JpaRepository<Notifications, Long> {
}
