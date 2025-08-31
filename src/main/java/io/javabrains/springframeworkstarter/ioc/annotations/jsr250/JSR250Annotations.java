/**
 * JSR 250 specify all standard annotation which are applied across multiple java frameworks
 *
 * Resource annotation
 * ======================
 * Those annotations inject external resources (as data source or JNDI environment object)
 *
 * {@code @Resource} allow to inject a bean resource and can be used in conjunction with {@code @Autowired} and {@code @Qualifier}:
 *  - If resource name isn't provided, the resource post processor will look for bean id, name or alias equal to the property name
 *
 * {@code @Resources} allow to declare multiple {@code @Resource} on the same property, constructor or method.
 *
 * Bean lifecycle annotations
 * ==========================
 * Those annotation marks methods to be executed at a specific time in the lifecycle of a component (bean)
 * generally inside a container (like application server or IOC container for Spring)
 *
 * {@code @PostConstruct} allow to execute a callback just after the dependencies injection of bean
 *
 * {@code @PreDestroy} allow to execute a callback before the object destruction
 *
 * Security annotations
 * =======================
 * Those annotations defines security roles and access rules for application component (bean), particularly in a Java EE context.
 *
 *  - {@code @RolesAllowed} : Specify security roles allowed to access a class or method
 *  - {@code @PermitAll} :  Grant access to all security roles to the annotated class, object, or method.
 *  - {@code @DenyAll} : Deny access to all security roles to the annotated class, object, or method.
 *  - {@code @RunAs} : Define the security role used to execute a component.
 *  - {@code @DeclareRoles} : Declare security roles used by the application
 *
 * Other annotations
 * ======================
 *  - {@code @Generated} : Mark a source which is generated automatically. Used by development tools
 *  - {@code @DataSourceDefinition} : Define a data source at the container level
 *  - {@code ManagedBean} : Define Managed Bean which are object handled by the container
 *     and which provides resource injection, lifecycle callbacks and interceptors.
 *
 *
 */
package io.javabrains.springframeworkstarter.ioc.annotations.jsr250;

import io.javabrains.springframeworkstarter.config.AppConfig;
import org.springframework.context.ApplicationContext;

public class JSR250Annotations {

  public static void test(){
    System.out.println("==================== JSR-250 Annotations ================================================");
    ApplicationContext context = AppConfig.getAbstractContext();

    Circle circle = context.getBean(Circle.class);
    circle.draw();
  }
}
