package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class InjectorTest {
    @Test
    void testInjectSuccess() {
        Injector injector = new Injector();
        SomeBean bean = new SomeBean();

        SomeBean injectedBean = injector.inject(bean);

        assertDoesNotThrow(() -> injectedBean.foo(), "Зависимости не были применены, метод foo() дал исключение");
    }
}