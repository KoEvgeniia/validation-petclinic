package ru.liga.petclinic.exception;

public class PatientNotFoundException extends RuntimeException {

    public PatientNotFoundException(Long id) {
        super("Not found patient with id = " + id);
    }
}
