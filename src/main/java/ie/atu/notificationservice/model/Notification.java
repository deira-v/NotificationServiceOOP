package ie.atu.notificationservice.model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long notificationID;

    private long reservationID;

    @NotBlank(message = "Equipment Tag is required.")
    private String equipmentTag;

    @NotBlank(message = "Email is required")
    @Email(message = "Student Email must be a valid email address.")
    private String studentEmail;

    private LocalDate notificationDate;
    private Boolean notificationStatus;

}
