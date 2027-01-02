package dev.sorokin.eventmanager.exception;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class ErrorMessageResponse {

    private final String message;
    private final String detailedMessage;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
    private final LocalDateTime dateTime;

    @Builder
    public ErrorMessageResponse(String message, String detailedMessage){
        this.message = message;
        this.detailedMessage = detailedMessage;
        this.dateTime = LocalDateTime.now();
    }

}
