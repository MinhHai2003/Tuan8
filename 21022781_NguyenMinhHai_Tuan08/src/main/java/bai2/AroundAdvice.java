package bai2;

import org.aopalliance.intercept.MethodInterceptor;
import org.aopalliance.intercept.MethodInvocation;

public class AroundAdvice implements MethodInterceptor {
    @Override
    public Object invoke(MethodInvocation invocation) throws Throwable {
        System.out.println("Around - Before method: " + invocation.getMethod().getName());
        try {
            Object result = invocation.proceed();
            System.out.println("Around - After method: " + invocation.getMethod().getName());
            return result;
        } catch (Exception e) {
            System.out.println("Around - Throw exception: " + invocation.getMethod().getName());
            throw e;
        }
    }
}
