import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class ProcessManager {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Менеджер процессов");

        // Списки для хранения процессов и их имен
        List<Process> processes = new ArrayList<>();
        List<String> names = new ArrayList<>();

        // Выбор программ для запуска
        System.out.println("Какие программы запустить?");
        System.out.println("1 - Блокнот");
        System.out.println("2 - Калькулятор");
        System.out.println("3 - Paint");
        System.out.println("4 - Все три программы");
        System.out.print("Введите номер: ");

        int choice = scanner.nextInt();
        scanner.nextLine(); // очищаем буфер после nextInt()

        // Запускаем программы по выбору
        switch (choice) {
            case 1:
                startProcess("блокнот", "notepad.exe", processes, names);
                break;
            case 2:
                startProcess("калькулятор", "calc.exe", processes, names);
                break;
            case 3:
                startProcess("paint", "mspaint.exe", processes, names);
                break;
            case 4:
                startProcess("блокнот", "notepad.exe", processes, names);
                startProcess("калькулятор", "calc.exe", processes, names);
                startProcess("paint", "mspaint.exe", processes, names);
                break;
            default:
                System.out.println("Неверный выбор! Запускаю все программы.");
                startProcess("блокнот", "notepad.exe", processes, names);
                startProcess("калькулятор", "calc.exe", processes, names);
                startProcess("paint", "mspaint.exe", processes, names);
        }

        // Показываем что запустилось
        showProcesses(processes, names);

        // Основной цикл управления
        while (true) {
            System.out.print("Введите имя процесса (или 'выход'): ");
            String input = scanner.nextLine();

            if (input.equals("выход")) {
                break;
            }

            // Ищем процесс
            int index = -1;
            for (int i = 0; i < names.size(); i++) {
                if (names.get(i).equals(input)) {
                    index = i;
                    break;
                }
            }

            if (index == -1) {
                System.out.println("Процесс не найден!");
            } else {
                System.out.print("Завершить процесс " + names.get(index) + "? (да/нет): ");
                String answer = scanner.nextLine();

                if (answer.equals("да")) {
                    stopProcess(index, processes, names);
                }
            }

            // Показываем обновленный список
            showProcesses(processes, names);
        }

        // Завершаем все процессы перед выходом
        System.out.println("Завершаем все процессы...");
        for (int i = processes.size() - 1; i >= 0; i--) {
            stopProcess(i, processes, names);
        }

        scanner.close();
        System.out.println("Программа завершена!");
    }

    // Метод для запуска процесса
    static void startProcess(String name, String command,
                             List<Process> processes, List<String> names) {
        try {
            Process process = Runtime.getRuntime().exec(command);
            processes.add(process);
            names.add(name);
            System.out.println("Запущен: " + name);
        } catch (IOException e) {
            System.out.println("Ошибка запуска " + name);
        }
    }

    // Метод для показа всех процессов
    static void showProcesses(List<Process> processes, List<String> names) {
        System.out.println("Запущенные процессы");
        if (processes.isEmpty()) {
            System.out.println("Нет запущенных процессов");
            return;
        }

        for (int i = 0; i < processes.size(); i++) {
            Process p = processes.get(i);
            System.out.println((i + 1) + ". " + names.get(i) +
                    " (PID: " + p.pid() + ", активен: " + p.isAlive() + ")");
        }
    }

    // Метод для остановки процесса
    static void stopProcess(int index, List<Process> processes, List<String> names) {
        Process process = processes.get(index);
        String name = names.get(index);

        if (process.isAlive()) {
            process.destroy();
            System.out.println("✓ Завершен: " + name);
        } else {
            System.out.println("Процесс " + name + " уже завершен");
        }

        processes.remove(index);
        names.remove(index);
    }
}