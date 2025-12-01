package ru.liga.petclinic.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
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
    @JsonFormat(pattern = "dd MMMM yyyy года в HH:mm")
    private LocalDateTime appointmentDate;
    private PetStatus status;
    private String description;

    public enum PetType {
        @JsonProperty("Cat")
        CAT,
        @JsonProperty("Dog")
        DOG,
        @JsonProperty("Fish")
        FISH
    }

    public enum PetStatus {
        @JsonProperty("Healthy")
        HEALTHY,
        @JsonProperty("Sick")
        SICK,
        @JsonProperty("Died")
        DIED
    }

}
