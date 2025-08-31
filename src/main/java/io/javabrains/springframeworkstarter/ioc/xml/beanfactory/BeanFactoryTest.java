package io.javabrains.springframeworkstarter.ioc.xml.beanfactory;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.beans.factory.xml.XmlBeanDefinitionReader;
import org.springframework.context.support.PropertySourcesPlaceholderConfigurer;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;

public class BeanFactoryTest {

  public static void test(){
    // Initialize a Triangle object using BeanFactory
    DefaultListableBeanFactory beanFactory = new DefaultListableBeanFactory();
    XmlBeanDefinitionReader xmlBeanDefinitionReader = new XmlBeanDefinitionReader(beanFactory);

    // Load Spring beans XML file
    Resource beanFile = new FileSystemResource("src/main/resources/spring.xml");
    xmlBeanDefinitionReader.loadBeanDefinitions(beanFile);

    // Load properties
    PropertySourcesPlaceholderConfigurer propertyConfig = new PropertySourcesPlaceholderConfigurer();
    propertyConfig.setLocation(new FileSystemResource("src/main/resources/application.properties"));
    propertyConfig.postProcessBeanFactory(beanFactory);


    BeanFactory factory = (BeanFactory) xmlBeanDefinitionReader.getRegistry();

    // Get bean using DefaultListableBeanFactory
    Triangle triangle = (Triangle) beanFactory.getBean("triangle");

    // Get bean from XmlBeanDefinitionReader.getRegistry()
    Triangle triangle1 = (Triangle) factory.getBean("triangle");

    Triangle triangle2 = (Triangle) factory.getBean("triangle-equilateral");

    // Bean with preset properties
    Rectangle rectangle = (Rectangle) factory.getBean("rectangle");

    // use Triangle object
    triangle.draw();
    triangle1.draw();
    triangle2.draw();

    // Rectangle with preset properties
    rectangle.draw();
  }
}
