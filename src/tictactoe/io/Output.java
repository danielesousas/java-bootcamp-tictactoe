package tictactoe.io;

public final class Output {
    private Output() {}  //só se consegue construir objetos de Output dentro da classe

    public static void writeNewLine() {write(null);}

    public static void write(Object obj) {
        write(obj, true);
    }

    public static void write(Object obj, boolean addNewLine) {
        if (obj == null) {
            System.out.println();
        } else {
            if (addNewLine) {
                System.out.println(obj);
            } else {
                System.out.print(obj);
            }
        }
    }
}
