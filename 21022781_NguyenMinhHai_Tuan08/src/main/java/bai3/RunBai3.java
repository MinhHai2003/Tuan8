package bai3;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class RunBai3 {
    public static void main(String[] args) {
        BeanFactory factory = new ClassPathXmlApplicationContext("configBai3.xml");
        Person person = (Person) factory.getBean("person");
        System.out.println(person);
        Person person2 = (Person) factory.getBean("person2");
        System.out.println(person2);
        Person person3 = (Person) factory.getBean("person3");
        System.out.println(person3);
        Person person4 = (Person) factory.getBean("person4");
        System.out.println(person4);
    }
}
