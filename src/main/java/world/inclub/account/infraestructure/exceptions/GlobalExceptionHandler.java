package world.inclub.account.infraestructure.exceptions;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.support.WebExchangeBindException;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AccountAlreadyExistsException.class)
    public Mono<ResponseEntity<Map<String, Object>>> handleCurrencyAlreadyExists(AccountAlreadyExistsException ex) {
        Map<String, Object> response = createErrorResponse(
            "CURRENCY_ALREADY_EXISTS",
            ex.getMessage(),
            HttpStatus.CONFLICT
        );
        return Mono.just(ResponseEntity.status(HttpStatus.CONFLICT).body(response));
    }


    @ExceptionHandler(WebExchangeBindException.class)
    public Mono<ResponseEntity<Map<String, Object>>> handleValidationException(WebExchangeBindException ex) {
        String errorMessage = ex.getBindingResult().getFieldErrors().stream()
            .map(error -> error.getField() + " " + error.getDefaultMessage())
            .reduce("Datos de entrada inválidos: ", (msg, err) -> msg + err + "; ");
        Map<String, Object> response = createErrorResponse(
            "VALIDATION_ERROR",
            errorMessage,
            HttpStatus.BAD_REQUEST
        );
        return Mono.just(ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response));
    }

    @ExceptionHandler(DuplicateKeyException.class)
    public Mono<ResponseEntity<Map<String, Object>>> handleDuplicateKey(DuplicateKeyException ex) {
        String message = "El recurso ya existe en la base de datos";
        
        if (ex.getMessage().contains("currency_code_key")) {
            message = "Ya existe una moneda con este código. Por favor, use un código diferente.";
        }
        
        Map<String, Object> response = createErrorResponse(
            "DUPLICATE_KEY",
            message,
            HttpStatus.CONFLICT
        );
        return Mono.just(ResponseEntity.status(HttpStatus.CONFLICT).body(response));
    }

    @ExceptionHandler(Exception.class)
    public Mono<ResponseEntity<Map<String, Object>>> handleGenericException(Exception ex) {
        Map<String, Object> response = createErrorResponse(
            "INTERNAL_SERVER_ERROR",
            "Ha ocurrido un error interno del servidor. Por favor, intente nuevamente.",
            HttpStatus.INTERNAL_SERVER_ERROR
        );
        return Mono.just(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response));
    }

    private Map<String, Object> createErrorResponse(String errorCode, String message, HttpStatus status) {
        Map<String, Object> response = new HashMap<>();
        response.put("timestamp", LocalDateTime.now());
        response.put("status", status.value());
        response.put("error", status.getReasonPhrase());
        response.put("errorCode", errorCode);
        response.put("message", message);
        response.put("path", "N/A");
        return response;
    }
}