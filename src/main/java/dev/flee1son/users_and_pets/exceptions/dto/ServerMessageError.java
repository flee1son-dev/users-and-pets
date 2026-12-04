package dev.flee1son.users_and_pets.exceptions.dto;

import java.time.LocalDateTime;

public record ServerMessageError(
        String message,

        String detailedMessage,

        LocalDateTime dateTime
) {
}
