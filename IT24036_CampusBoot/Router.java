import java.lang.reflect.Method;

/** Dispatches a path string to the matching @Route method on a registered bean. */
public class Router {
    private final Container container;

    public Router(Container container) {
        this.container = container;
    }

    public void dispatch(String path) throws Exception {
        for (Object bean : container.getBeans().values()) {
            for (Method method : bean.getClass().getDeclaredMethods()) {
                if (!method.isAnnotationPresent(Route.class)) continue;
                if (method.getAnnotation(Route.class).path().equals(path)) {
                    method.setAccessible(true);
                    Object result = method.invoke(bean);
                    System.out.println("[Router] " + path + " -> " + result);
                    return;
                }
            }
        }
        System.out.println("[Router] " + path + " -> 404 Not Found: " + path);
    }
}
