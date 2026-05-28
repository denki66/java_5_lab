package org.example;

/**
 * Альтернативная реализация {@link SomeInterface}.
 */
public class OtherImpl implements SomeOtherInterface{
    /**
     * Реализация метода, выводящего символ "B" поток вывода.
     */
    @Override
    public void doSomeOther()
    {
        System.out.println("B");
    }
}
