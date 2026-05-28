package org.example;

/**
 * Реализация  {@link SomeOtherInterface}.
 */
public class SODoer implements SomeOtherInterface{
    /**
     * Реализация метода, выводящего символ "C" в поток вывода.
     */
    @Override
    public void doSomeOther()
    {
        System.out.println("C");
    }
}
