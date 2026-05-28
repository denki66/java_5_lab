package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

/**
 * Класс тестирования для проверки работоспособности
 * механизма внедрения зависимостей в классе {@link Injector}.
 */
class InjectorTest {
    /**
     * Тестирует успешное внедрение зависимостей.
     * <p>
     * Проверяет, что после обработки объекта через метод {@code inject},
     * вызов методов внедренных зависимостей не приводит к
     * {@link NullPointerException}.
     */
    @Test
    void testInjectSuccess() {
        Injector injector = new Injector();
        SomeBean bean = new SomeBean();

        SomeBean injectedBean = injector.inject(bean);

        assertDoesNotThrow(() -> injectedBean.foo(), "Зависимости не были применены, метод foo() дал исключение");
    }
}