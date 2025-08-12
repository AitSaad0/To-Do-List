package todolist;

import java.io.*;

enum FileState {
    OPEN, CLOSE;
}

public class AppFile extends FileInputStream {
    String fileName;

    AppFile(String fileName) throws FileNotFoundException {
        super(fileName);
    }

    void readFile() throws IOException {
        int i;
        do {
            i = this.read();
            if (i != -1)
                System.out.print((char) i);
        } while (i != -1);
       


    }

}
