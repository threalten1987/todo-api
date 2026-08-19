package com.taraya.todo;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link TodoApiApplication}.
 */
@Generated
public class TodoApiApplication__BeanDefinitions {
  /**
   * Get the bean definition for 'todoApiApplication'.
   */
  public static BeanDefinition getTodoApiApplicationBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(TodoApiApplication.class);
    beanDefinition.setInstanceSupplier(TodoApiApplication::new);
    return beanDefinition;
  }
}
