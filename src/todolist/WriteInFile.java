package todolist;

import java.io.*;

public class WriteInFile extends FileOutputStream {
    private String fileName;
    static private int id = 0;

    WriteInFile(String fileName) throws FileNotFoundException {
        super(fileName, true);
    }

    void addTask(Task task) throws FileNotFoundException {
        int i = 0;
        int NameSize = task.getName().length();
        int DescSize = task.getDescription().length();
        int StateSize = task.getState().length();

        int NameWhiteSpace = 20 - NameSize;
        int DescriptionWhiteSpace = 40 - DescSize;

        char whiteSpace = ' ';
        try {

            this.write(System.lineSeparator().getBytes());

            while (i < NameSize && i < 20) {
                this.write((char) task.getName().charAt(i++));
            }
            for (int j = 0; j < NameWhiteSpace; j++) {
                this.write((char) whiteSpace);
            }
            this.write((char) '|');
            i = 0;
            while (i < DescSize && i < 40) {
                this.write((char) task.getDescription().charAt(i++));
            }
            for (int j = 0; j < DescriptionWhiteSpace - 1; j++) {
                this.write((char) whiteSpace);
            }
            this.write((char) '|');
            i = 0;
            while (i < StateSize) {
                this.write((char) task.getState().charAt(i++));
            }

        } catch (IOException e) {

        }
    }

    

}
