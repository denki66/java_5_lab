package org.example;

/**
 * Основная реализация  {@link SomeInterface}.
 */
public class SomeImpl implements SomeInterface{
    /**
     * Реализация метода, выводящего символ "A".
     */
    @Override
    public void doSomething()
    {
        System.out.println("A");
    }
}
