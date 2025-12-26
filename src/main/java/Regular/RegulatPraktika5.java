package Regular;

import java.util.Scanner;
import java.util.regex.Pattern;

public class RegulatPraktika5{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out. print("Укажите ваш пароль: ");
        String str = sc.next();
        String PATTERN_PASSWORD = ".*[\\d].*";
        String d = (Pattern.matches(PATTERN_PASSWORD, str)) ? "Ваш пароль верен!" : "В вашем пароле нет цифр!";
        System.out.println(d);
    }
}
