package ie.atu.notificationservice.service;

import ie.atu.notificationservice.client.ReservationClient;
import ie.atu.notificationservice.model.Notification;
import ie.atu.notificationservice.model.Reservation;
import ie.atu.notificationservice.repository.NotificationRepo;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class NotificationService {
    private final ReservationClient reservationClient;
    private final NotificationRepo notificationRepo;


    public NotificationService(ReservationClient reservationClient, NotificationRepo notificationRepo){
        this.reservationClient = reservationClient;
        this.notificationRepo = notificationRepo;
    }

    public Notification createNotification(Long reservationId){
        Reservation reservation = reservationClient.getReservation(reservationId);
        Notification notification = new Notification();
        notification.setReservationID(reservationId);
        notification.setEquipmentTag(reservation.getEquipmentTag());
        notification.setStudentEmail(reservation.getStudentEmail());
        notification.setNotificationDate(LocalDate.now());
        notification.setNotificationStatus(Boolean.TRUE);
        notificationRepo.save(notification);

        return notification;
    }
}
