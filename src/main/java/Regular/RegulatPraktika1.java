package Regular;
import java.util.Scanner;
import java.util.regex.Pattern;

public class RegulatPraktika1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out. print("Укажите ваш пароль: ");
        String str = sc.next();
        String PATTERN_PASSWORD = "^[a-zA+z\\d\\^$%@#&*!?]+";
        String d = (Pattern.matches(PATTERN_PASSWORD, str)) ? "Ваш пароль верен!" : "В пароле присутствуют недопустимые символы!";
        System.out.println(d);
    }
}
