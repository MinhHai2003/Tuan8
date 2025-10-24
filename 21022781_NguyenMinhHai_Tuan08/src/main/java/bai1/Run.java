package bai1;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Run {
    public static void main(String[] args) {
        BeanFactory factory = new ClassPathXmlApplicationContext("config.xml");
        Employee employee = (Employee) factory.getBean("employee");
        employee.show();
    }
}
