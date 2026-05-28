package org.example;

/**
 * Bean-класс, выступающий в роли клиента для механизма внедрения зависимостей.
 * Зависимости этого класса не инициализируются напрямую через new,
 * а внедряются через рефлексию.
 */
public class SomeBean {
    /**
     * Поле для хранения реализации {@link SomeInterface}.
     * Подлежит автоматическому внедрению зависимости.
     */
    @AutoInjectable
    private SomeInterface field1;

    /**
     * Поле для хранения реализации {@link SomeOtherInterface}.
     * Подлежит автоматическому внедрению зависимости.
     */
    @AutoInjectable
    private SomeOtherInterface field2;

    /**
     * Метод, инкапсулирующий вызов логики внедренных зависимостей.
     * <p>
     * Вызов данного метода без предварительного внедрения зависимостей
     * приведет к выбросу {@link NullPointerException}.
     */
    public void foo(){
        field1.doSomething();
        field2.doSomeOther();
    }
}
