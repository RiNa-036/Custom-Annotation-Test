import java.lang.reflect.Field;
import java.util.LinkedHashMap;
import java.util.Map;

/** A tiny IoC container: scans classes, creates @Component beans, injects @Value fields. */
public class Container {
    private final Map<String, Object> beans = new LinkedHashMap<>();

    public void scan(Class<?>... classes) throws Exception {
        for (Class<?> cls : classes) {
            if (!cls.isAnnotationPresent(Component.class)) {
                System.out.println("[Container] Skipped: " + cls.getSimpleName() + " (no @Component)");
                continue;
            }
            Component c = cls.getAnnotation(Component.class);
            String name = c.value().isEmpty() ? decapitalize(cls.getSimpleName()) : c.value();
            Object instance = cls.getDeclaredConstructor().newInstance();
            beans.put(name, instance);
            System.out.println("[Container] Registered: " + name + " (" + cls.getSimpleName() + ")");
        }
    }

    public void injectValues(Map<String, String> config) throws Exception {
        for (Object bean : beans.values()) {
            for (Field field : bean.getClass().getDeclaredFields()) {
                if (!field.isAnnotationPresent(Value.class)) continue;

                String key = field.getAnnotation(Value.class).value();
                String raw = config.get(key);
                if (raw == null) {
                    System.out.println("[Container] Missing config key: " + key);
                    continue;
                }

                field.setAccessible(true);
                Class<?> type = field.getType();
                if (type == int.class || type == Integer.class) {
                    field.set(bean, Integer.parseInt(raw));
                } else if (type == boolean.class || type == Boolean.class) {
                    field.set(bean, Boolean.parseBoolean(raw));
                } else {
                    field.set(bean, raw);
                }
                System.out.println("[Container] Injected: " + key + " -> "
                        + bean.getClass().getSimpleName() + "." + field.getName());
            }
        }
    }

    public Map<String, Object> getBeans() {
        return beans;
    }

    public Object getBean(String name) {
        return beans.get(name);
    }

    private String decapitalize(String s) {
        return Character.toLowerCase(s.charAt(0)) + s.substring(1);
    }
}
