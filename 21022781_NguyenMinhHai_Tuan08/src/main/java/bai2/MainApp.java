package bai2;

import org.springframework.context.ApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        ApplicationContext context = new org.springframework.context.support.ClassPathXmlApplicationContext("config.xml");
        HelloAOP obj = (HelloAOP) context.getBean("helloProxy");
        obj.method1();
        System.out.println('\n');
        obj.method2();
        System.out.println('\n');
        obj.method3();
    }
}
