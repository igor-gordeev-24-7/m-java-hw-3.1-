import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        TodoTask todoTask1 = new TodoTask(1, "task1", "description1", false);

        TodoTasks todoTasks = new TodoTasks();
        todoTasks.addTodoTask(todoTask1);

        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {

            System.out.println("\nВыберите действие:");
            System.out.println("1. Добавить запись");
            System.out.println("2. Редактировать запись");
            System.out.println("3. Удалить запись");
            System.out.println("4. Показать все записи");

            System.out.println("5. Выход");
            System.out.print("Введите номер действия: ");

                switch (scanner.nextInt()) {
                    case 1:
                        scanner.nextLine();

                        int id;
                        while (true) {
                            System.out.println("Введите id");
                            if (scanner.hasNextInt()) {
                                id = scanner.nextInt();
                                scanner.nextLine();
                                break;
                            } else {
                                System.out.println("Введите число");
                                scanner.nextLine();
                            }
                        }

                        System.out.println("Введите titile");
                        String title = scanner.nextLine();

                        System.out.println("Введите description");
                        String description = scanner.nextLine();


                        TodoTask todoTask = new TodoTask(id, title, description, false);

                        todoTasks.addTodoTask(todoTask);
                        System.out.println(todoTasks.toString());
                        System.out.println(todoTask.toString());
                        break;

                    case 2:
                        scanner.nextLine();

                        while (true) {
                            System.out.println("Введите id редактируемой записи");
                            id = scanner.nextInt();
                            if (todoTasks.taskExists(id)) {
                                System.out.println("Задача с id - " + id + " найдена");
                                System.out.println(todoTasks.findTaskById(id));

                                System.out.println("Выберите пункт для зменений:");
                                System.out.println("1 - title");
                                System.out.println("2 - description");
                                System.out.println("3 - status");

                                switch (scanner.nextInt()) {
                                    case 1:
                                        scanner.nextLine();

                                        System.out.println("Введите новый title");
                                        title = scanner.nextLine();
                                        todoTasks.findTaskById(id).setTitle(title);
                                        System.out.println(todoTasks.findTaskById(id));
                                        break;

                                    case 2:
                                        scanner.nextLine();

                                        System.out.println("Введите новый description");
                                        description = scanner.nextLine();
                                        todoTasks.findTaskById(id).setDescription(description);
                                        System.out.println(todoTasks.findTaskById(id));
                                        break;

                                    case 3:
                                        scanner.nextLine();

                                        TodoTask changedTask = todoTasks.findTaskById(id);
                                        changedTask.setStatus();
                                        System.out.println("Статус изменен на - " + changedTask.getStatus());
                                        break;
                                }
                            } else {
                                System.out.println("Задача с id - " + id + " не найдена");
                            }
                        }

                    case 3:
                        scanner.nextLine();
                        System.out.println("Введите id удаляемой записи");
                        id = scanner.nextInt();

                        if (todoTasks.taskExists(id)) {
                            todoTasks.deleteTodoTaskSimple(id);
                        }
                        break;

                    case 4:
                        scanner.nextLine();

                        System.out.println(todoTasks.toString());
                        break;

                    case 5:
                        scanner.nextLine();
                        System.out.println("Выход из программы");
                        exit = true;
                        break;
                }
        }
    }
}