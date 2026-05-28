package hackathon003.hnk24cntt1_it211_phamphuonganh_de003.aspects;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class GlobalWatchAspect {

    @Before("execution(* hackathon003.hnk24cntt1_it211_phamphuonganh_de003.service.IWatchService.addNewWatch(..))")
    public void logBeforeAddMethod(JoinPoint joinPoint){
        String methodName = joinPoint.getSignature().getName();
        log.info("Phương thức {} được gọi đến thực thi - thêm mới thực thể Watch", methodName);
    }

    @Before("execution(* hackathon003.hnk24cntt1_it211_phamphuonganh_de003.service.IWatchService.update*(..))")
    public void logBeforeUpdateMethod(JoinPoint joinPoint){
        String methodName = joinPoint.getSignature().getName();
        log.info("Phương thức {} được gọi đến thực thi cập nhật thông tin", methodName);
    }
}
