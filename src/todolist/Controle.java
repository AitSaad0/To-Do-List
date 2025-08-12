package todolist;

import java.io.*;

public class Controle {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    PrintWriter pw = new PrintWriter(System.out, true);
    char choix;

    void printOptions() {
        pw.println();
        pw.println("-------------------------------------------------------------------------");
        pw.println();
        pw.println("Pour Ajouter une tache veuillez entrer 1");
        pw.println("Pour Supprimer une tache veuillez entrer 2");
        pw.println("Pour Modifier une tache veuillez entrer 3");
        pw.println("Pour Quitter l'application veuillez entrer q");

    }

    void userInput() throws IOException {
        String input = br.readLine();
        if (input != null && !input.isEmpty()) {
            choix = input.charAt(0);
        }
    }

    void firstOpt(Task task, WriteInFile appFile) throws IOException {

        pw.println("Veuillez entrer le nom de la tâche :");
        String name = br.readLine();

        pw.println("Veuillez entrer la description de la tâche :");
        String description = br.readLine();

        pw.println("Veuillez entrer l'état (NOTYET, INPROGRESS, DONE) ou laissez vide :");
        String taskString = br.readLine().toUpperCase();

        TaskState taskState = null;
        if (!taskString.isEmpty()) {
            taskState = TaskState.valueOf(null, taskString);
        } else {
            pw.println("⚠ État invalide, il sera ignoré.");
        }

        // Création de la tâche selon ce qui est rempli
        if (!name.isEmpty() && !description.isEmpty() && taskState != null) {
            task = new Task(name, description, taskState);
        } else if (!name.isEmpty() && !description.isEmpty()) {
            task = new Task(name, description);
        } else if (!name.isEmpty()) {
            task = new Task(name);
        } else {
            task = new Task();
        }

        appFile.addTask(task);
    }

    void secondOpt(String fileName) throws IOException {
        File file = new File(fileName);

        pw.println("Veuillez entrer le nom de la tâche à supprimer");
        String taskName = br.readLine();

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            StringBuilder sb = new StringBuilder();

            while ((line = br.readLine()) != null) {

                if (!line.trim().startsWith(taskName)) {
                    sb.append(line).append(System.lineSeparator());
                }
            }

            try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
                bw.write(sb.toString());
            }

            System.out.println("Task \"" + taskName + "\" deleted successfully!");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    void thirdOpt(String fileName) throws IOException {
        File file = new File(fileName);

        pw.println("Veuillez entrer le nom de la tâche à modifier :");
        String taskName = br.readLine().trim();

        pw.println("Veuillez entrer le nouvel état (NOTYET, INPROGRESS, DONE) :");
        String taskString = br.readLine().trim().toUpperCase();

        // Optional: validate TaskState
        try {
            TaskState.valueOf(taskString); // will throw if invalid
        } catch (IllegalArgumentException e) {
            pw.println("⚠ État invalide, opération annulée.");
            return;
        }

        StringBuilder sb = new StringBuilder();

        try (BufferedReader fileReader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = fileReader.readLine()) != null) {
                if (line.trim().startsWith(taskName)) {
                    String[] parts = line.split("\\|");
                    if (parts.length == 3) {
                        parts[2] = taskString;
                        line = parts[0] + "|" + parts[1] + "|" + parts[2];
                    }
                }else{
                    pw.println("task n'existe pas");
                    System.exit(0);
                }
                sb.append(line).append(System.lineSeparator());
            }
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            bw.write(sb.toString());
        }

       
    }

    void actionBasedOnInput(Task task, WriteInFile appFile, String fileName) throws IOException {
        switch (choix) {
            case '1':
                firstOpt(task, appFile);
                break;
            case '2':
                secondOpt(fileName);
                break;
            case '3':
                thirdOpt(fileName);
                break;
            case 'q':
            case 'Q':
                System.out.println("Fermeture du programme...");
                System.exit(0);
                break;
        }
    }
}
