package org.example;

import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.Properties;

public class Injector {
    private Properties properties;

    public Injector()
    {
        properties = new Properties();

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
