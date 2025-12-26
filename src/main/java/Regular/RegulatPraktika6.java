package Regular;

import java.util.regex.Pattern;
import java.util.Scanner;

public class RegulatPraktika6{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out. print("Укажите ваш цвет: ");
        String PASSWORD_PATTERN = "rgb\\((([0-9]|1\\d\\d?|2[0-4]\\d|25[0-5]),){2}([0-9]|1\\d\\d?|2[0-4]\\d|25[0-5])\\)";
        String d =  (Pattern.matches(PASSWORD_PATTERN, sc.nextLine() ) ) ? "Все корректно" : "Что-то пошло не так";
        System.out.println(d);
    }
}

