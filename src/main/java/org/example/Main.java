package org.example;

/**
 * Точка входа в приложение.
 * Демонстрирует инициализацию класса {@link SomeBean} через {@link Injector}
 * и вызов его бизнес-методов.
 */
public class Main {
    /**
     * Метод для запуска демонстрации.
     */
    public static void main(String[] args) {
        SomeBean sb = (new Injector()).inject(new SomeBean());

        sb.foo();
    }
}