package customer.manage.module.exception;

import customer.manage.module.common.MethodResult;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(AppException.class)
    public ResponseEntity<MethodResult<?>> handlerAppException(AppException exception){
        MethodResult<?> result = new MethodResult<>(null, exception.getMessage(),false,false,0);

        return ResponseEntity.badRequest().body(result);
    }
}
