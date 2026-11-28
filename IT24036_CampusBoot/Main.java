import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws Exception {
        Map<String, String> config = new HashMap<>();
        config.put("app.name", "CampusBoot");
        config.put("pass.mark", "40");

        Container container = new Container();
        container.scan(GradeController.class, ReportPrinter.class);
        container.injectValues(config);

        System.out.println("--- Validation ---");
        Validator.validate(new Student());

        System.out.println("--- Routing ---");
        Router router = new Router(container);
        router.dispatch("/hello");
        router.dispatch("/status");
        router.dispatch("/unknown");
    }
}
