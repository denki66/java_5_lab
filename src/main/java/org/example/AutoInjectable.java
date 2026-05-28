package org.example;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;


/**
 * Аннотация для реализации внедрения зависимостей.
 *
 * Поля, помеченные данной аннотацией, будут автоматически проинициализированы
 * объектами соответствующих классов во время выполнения программы.
 */
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface AutoInjectable {
}
