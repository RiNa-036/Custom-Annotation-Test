@Component
public class GradeController {

    @Value("app.name")
    private String appName;

    @Value("pass.mark")
    private int passMark;

    @Route(path = "/hello")
    public String hello() {
        return "Welcome to " + appName;
    }

    @Route(path = "/status")
    public String status() {
        return "Pass mark is " + passMark;
    }
}
