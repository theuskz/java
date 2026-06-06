import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TaskManager manager = new TaskManager();

        manager.loadTasks();
        int option;

        do {
            System.out.println("\n=== TO-DO LIST ===");
            System.out.println("1 - Adicionar tarefa");
            System.out.println("2 - Listar tarefas");
            System.out.println("3 - Marcar como concluída");
            System.out.println("4 - Remover tarefa");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1:
                    System.out.print("Nome da tarefa: ");
                    String name = sc.nextLine();
                    manager.addTask(name);
                    break;
                case 2:
                    manager.listTasks();
                    break;

                case 3:
                    System.out.print("Índice da tarefa: ");
                    int doneIndex = sc.nextInt();
                    manager.removeTask(doneIndex);
                    break;

                case 4:
                    System.out.print("Índice da tarefa: ");
                    int removeIndex = sc.nextInt();
                    manager.removeTask(removeIndex);
                    break;

                case 0:
                    System.out.println("Saindo");
                    break;

                default:
                    System.out.println("Opção inválida");
            }

        } while (option != 0);

        sc.close();
    }
}