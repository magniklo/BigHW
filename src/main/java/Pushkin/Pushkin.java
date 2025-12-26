package Pushkin;

import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.regex.Pattern;

public class Pushkin {
    public static void main(String[] args) throws FileNotFoundException {

        Scanner scanner = new Scanner(new File("pushkin.txt"));

        Pattern[] patterns = {
                Pattern.compile(".*[Я].*|.*мне.*|.*моё.*"),
                Pattern.compile(".*море.*|.*моря.*|.*морю.*|.*морем.*"),
                Pattern.compile(".*муза.*"),
                Pattern.compile(".*любовь.*"),
                Pattern.compile(".*ветры.*веют.*"),
                Pattern.compile(".*друзья.*"),
                Pattern.compile(".*поэт.*"),
                Pattern.compile(".*взор.*(вс)?тревожит.*") // шаблон поиска
        };

        String[] labels = {
                "Я, мне, моё",
                "море, моря, морю, морем",
                "муза",
                "любовь",
                "ветры, веют",
                "друзья",
                "поэт",
                "взор, тревожит"
        };

        int[] counts = new int[patterns.length];

        int lineNumber = 0;

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            lineNumber++;

            for (int i = 0; i < patterns.length; i++) {
                if (counts[i] < 5 && patterns[i].matcher(line).find()) {
                    System.out.println(lineNumber + ": " + line + " (" + labels[i] + ")");
                    counts[i]++;
                }
            }
        }

        scanner.close();
    }
}

