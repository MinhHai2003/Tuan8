package bai2;

import org.springframework.aop.ThrowsAdvice;

public class ThrowAdvice implements ThrowsAdvice {
    public void afterThrowing(Exception ex) {
        System.out.println("Throw exception: " + ex.getMessage());
    }
}
