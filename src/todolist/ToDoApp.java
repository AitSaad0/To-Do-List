package todolist;

import java.io.*;

public class ToDoApp {
    static public void main(String args[]) {
        Task task = new Task();
        Controle controle = new Controle();

        
        while(true){

            try (AppFile appFile = new AppFile(args[0])) {
                appFile.readFile();
            } catch (FileNotFoundException e) {
                System.out.println("Fichier n'existe pas");
            } catch (IOException e) {
                System.out.println("IOException");
            }
    
            try(WriteInFile appFile = new WriteInFile(args[0])){
                controle.printOptions();
                controle.userInput();
                controle.actionBasedOnInput(task, appFile, args[0]);

                
            }catch(IOException e){
                System.out.println("IOException");
            }
        }
        

    }
}
