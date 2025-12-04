import java.util.ArrayList;
import java.util.Iterator;

public class TodoTasks {

    ArrayList<TodoTask> todoTasks = new ArrayList<TodoTask>();

    public void addTodoTask(TodoTask todoTask) {
        todoTasks.add(todoTask);
    }

    public void deleteTodoTaskSimple(int id) {
       Iterator<TodoTask> iterator = todoTasks.iterator();
       boolean found = false;

       while (iterator.hasNext()) {
           TodoTask todoTask = iterator.next();
           if (todoTask.getId() == id) {
               System.out.println("Удалена запись с id - " + todoTask.getId() + "\n");
               System.out.println("Title: " + todoTask.getTitle());
               todoTasks.remove(todoTask);
               found = true;
               break;
           }
       }
       if (!found) {
           System.out.println("Запись с таким id не найдена id - " + id + "\n");
       }
    }

    // Найти задачу по ID
    public TodoTask findTaskById(int id) {
        for (TodoTask task : todoTasks) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }

    // Проверяем существует ли задача с таким ID
    public boolean taskExists(int id) {
        if (findTaskById(id) != null) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public String toString() {
        return "TodoTasks{" +
                "todoTasks=" + todoTasks +
                '}';
    }
}


