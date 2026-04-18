package Projects.lovable_project.error;


import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.accept.ApiVersionResolver;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ApiError> handleBadRequest(BadRequestException ex){
        ApiError apiError = new ApiError(HttpStatus.BAD_REQUEST,ex.getMessage());
        log.error(apiError.toString(),ex);
        return ResponseEntity.status(apiError.status()).body(apiError);
    }

    @ExceptionHandler(ResoueceNotFoundException.class)
    public ResponseEntity<ApiError> handleResourceNotFoundException(ResoueceNotFoundException ex){
        ApiError apiError = new ApiError(HttpStatus.NOT_FOUND,ex.getResourceName()+"with id"+ex.getResourceId());
        log.error(apiError.toString(),ex);
        return ResponseEntity.status(apiError.status()).body(apiError);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidArgumentsException(MethodArgumentNotValidException ex){
            var result = ex.getBindingResult().getFieldErrors().stream()
                    .map(error->new ApiFieldError(error.getField(),error.getDefaultMessage())).toList();
            ApiError apiError = new ApiError(HttpStatus.BAD_REQUEST,"validation failed",
                    result);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiError);


    }

    
}
