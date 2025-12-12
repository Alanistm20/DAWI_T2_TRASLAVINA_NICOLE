package pe.cibertec.DAWI_T2_TRASLAVINA_API.cibermarket.exception;


import java.time.LocalDateTime;

public record ApiError(
        LocalDateTime timestamp,
        int status,
        String error,
        String message,
        String path
) {}
