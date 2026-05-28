package hackathon003.hnk24cntt1_it211_phamphuonganh_de003.aspects;


import hackathon003.hnk24cntt1_it211_phamphuonganh_de003.exceptions.NotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice

public class GlobalExceptionHandler {

    // catch 404
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<String> handleNotFoundExc(NotFoundException exception){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
    }

    // catch 400
    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<String> handleMissingRequestParamExc(){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Phương thức thực thi không được hỗ trợ vui lòng kiểm tra lại");
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleMissingRequestParamExc(MethodArgumentNotValidException exception){
        Map<String, String> errors = new HashMap<>();
        exception.getFieldErrors().forEach(fe-> {
            errors.put(fe.getField(), fe.getDefaultMessage());
        });
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }
}
