package multiexecutor1;

import java.util.ArrayList;
import java.util.List;

// كلاس MultiExecutor مسؤول عن تشغيل المهام في Threads
class MultiExecutor {
    private final List<Runnable> tasks;

    public MultiExecutor(List<Runnable> tasks) {
        this.tasks = tasks;
    }

    public void executeAll() {
        List<Thread> threads = new ArrayList<>();

        for (Runnable task : tasks) {
            Thread thread = new Thread(task);
            threads.add(thread);
            thread.start();
        }

        // ننتظر كل الثريدات تنتهي قبل ما يخلص البرنامج
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted: " + e.getMessage());
            }
        }
    }
}

// الكلاس الرئيسي اللي فيه الـ main
public class Multiexecutor1 {
    public static void main(String[] args) {
        // تعريف بعض المهام
        Runnable task1 = () -> System.out.println("Task 1 running in " + Thread.currentThread().getName());
        Runnable task2 = () -> System.out.println("Task 2 running in " + Thread.currentThread().getName());
        Runnable task3 = () -> System.out.println("Task 3 running in " + Thread.currentThread().getName());

        // إضافة المهام لقائمة
        List<Runnable> taskList = new ArrayList<>();
        taskList.add(task1);
        taskList.add(task2);
        taskList.add(task3);

        // إنشاء كائن من MultiExecutor
        MultiExecutor executor = new MultiExecutor(taskList);

        // تشغيل كل المهام معًا
        executor.executeAll();
    }
}
