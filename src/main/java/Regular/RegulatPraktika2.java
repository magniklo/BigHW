package Regular;

import java.util.Scanner;
import java.util.regex.Pattern;

public class RegulatPraktika2{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out. print("Укажите ваш пароль: ");
        String str = sc.next();
        String PATTERN_PASSWORD = ".{8,}";
        String d = (Pattern.matches(PATTERN_PASSWORD, str)) ? "Ваш пароль верен!" : "Ваш пароль менее 8 символов!";
        System.out.println(d);
    }
}
