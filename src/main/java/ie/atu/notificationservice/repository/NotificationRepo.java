package ie.atu.notificationservice.repository;

import ie.atu.notificationservice.model.Notification;
import ie.atu.notificationservice.model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepo extends JpaRepository<Notification, Long> {

}
