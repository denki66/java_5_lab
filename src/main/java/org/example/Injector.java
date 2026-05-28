package org.example;

import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.Properties;

/**
 * Контейнер внедрения зависимостей.
 * <p>
 * Отвечает за чтение конфигурации, связывания интерфейсов и реализаций
 * из файла properties и внедрение зависимостей в поля объектов
 * с помощью Reflection.
 */
public class Injector {
    private Properties properties;

    public Injector()
    {
        /** * Объект для хранения конфигурационных пар "ключ-значение".
         */
        properties = new Properties();

        /**
         * Конструктор по умолчанию.
         * Инициализирует объект {@link Properties} и загружает конфигурацию
         * из файла config.properties.
         */
        try(InputStream in = getClass().getClassLoader().getResourceAsStream("config.properties"))
        {
            if(in != null){
                properties.load(in);
            }
            else
            {
                System.err.println("Ошибка с файлом config.properties");
            }
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    /**
     * Метод для автоматического внедрения зависимостей в переданный объект.
     * <p>
     * Метод сканирует все поля переданного объекта. Если поле помечено
     * аннотацией {@link AutoInjectable}, метод определяет тип поля,
     * находит соответствующий класс реализации в настройках, создает экземпляр
     * этого класса и присваивает его полю.
     *
     * @param object Экземпляр объекта, в поля которого необходимо внедрить зависимости.
     * @param <T>    Параметризованный тип передаваемого объекта.
     * @return Тот же самый объект с инициализированными полями-зависимостями.
     */
    public <T> T inject(T object) {
        Class<?> cls = object.getClass();

        Field[] fields = cls.getDeclaredFields();

        for (Field field : fields) {
            if (field.isAnnotationPresent(AutoInjectable.class)) {

                String interfaceName = field.getType().getName();

                String implClassName = properties.getProperty(interfaceName);

                if (implClassName != null) {
                    try {
                        Class<?> implClass = Class.forName(implClassName);

                        Object implInstance = implClass.getDeclaredConstructor().newInstance();

                        field.setAccessible(true);

                        field.set(object, implInstance);

                    } catch (Exception e) {
                        System.err.println("Ошибка при внедрении зависимости в поле: " + field.getName());
                        e.printStackTrace();
                    }
                }
            }
        }
        return object;
    }
}
