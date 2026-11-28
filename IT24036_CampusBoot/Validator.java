import java.lang.reflect.Field;

/** Reads @Range annotations on int fields and reports violations. */
public class Validator {
    public static int validate(Object obj) throws Exception {
        int violations = 0;
        for (Field field : obj.getClass().getDeclaredFields()) {
            if (!field.isAnnotationPresent(Range.class)) continue;

            Range range = field.getAnnotation(Range.class);
            field.setAccessible(true);
            int actual = field.getInt(obj);

            if (actual < range.min() || actual > range.max()) {
                System.out.println("VIOLATION: " + field.getName() + " - "
                        + range.message() + " (actual: " + actual + ")");
                violations++;
            } else {
                System.out.println("OK");
            }
        }
        return violations;
    }
}
