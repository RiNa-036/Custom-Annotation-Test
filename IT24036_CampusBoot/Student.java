public class Student {

    @Range(min = 0, max = 100, message = "Score must be between 0 and 100")
    private int score = 120;      // invalid

    @Range(min = 18, max = 60)
    private int age = 21;         // valid

    @Range(min = 1, max = 8)
    private int semester = 15;    // invalid (default message)
}
