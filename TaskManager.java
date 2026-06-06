import java.io.*;
import java.util.*;

public class TaskManager {
    private List<Task> tasks = new ArrayList<>();
    private final String fileName = "tasks.txt";

    public void addTask(String name) {
        tasks.add(new Task(name));
        saveTasks();
    }

    public void listTasks() {
        if (tasks.isEmpty()) {
            System.out.println("Nenhuma tarefa encontrada.");
            return;
        }

        for (int i = 0; i < tasks.size(); i++) {
            System.out.println(i + " - " + tasks.get(i));
        }
    }

    public void markTaskDOne(int index) {
        if (index >= 0 && index < tasks.size()) {
            tasks.get(index).markDone();
            saveTasks();
        } else {
            System.out.println("Índice inválido");
        }
    }

    public void removeTask(int index) {
        if (index >= 0 && index < tasks.size()) {
            tasks.remove(index);
            saveTasks();
        } else {
            System.out.println("Índice inválido.");
        }
    }

    public void loadTasks() {
        tasks.clear();

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                Task task = new Task(parts[0]);

                if (parts.length > 1 && parts[1].equals("1")) {
                    task.markDone();
                }

                tasks.add(task);
            }
        } catch (IOException e) {
            //arquivo ainda não existe
        }
    }

    public void saveTasks() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            for (Task t : tasks) {
                pw.println(t.getName() + "|" + (t.isDone() ? "1" : "0"));
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar tarefas.");
        }
    }
}