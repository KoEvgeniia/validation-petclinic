package ru.liga.petclinic.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;


@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PatientDto {
    private Long id;
    private String nickname;
    private PetType type;
    private LocalDateTime appointmentDate;
    private PetStatus status;
    private String description;

    public enum PetType {
        CAT, DOG, FISH
    }

    public enum PetStatus {
        HEALTHY, SICK, DIED
    }

}
