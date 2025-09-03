package tictactoe.io;

import java.util.Scanner;

public class Input {
    private Input() {}

    public static String read(String message) {
       /* Scanner scanner = new Scanner(System.in);
        return scanner.nextLine(); */
        if (message != null){
            Output.write(message + " ");
        }

        return new Scanner(System.in).nextLine();
    }
}
