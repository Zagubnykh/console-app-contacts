package org.example;

import org.example.services.ContactService;
import org.example.services.FileContactSaver;

import java.util.Scanner;

public class ConsoleApplication implements org.example.ApplicationInterface {

    private final ContactService service;
    private final FileContactSaver saver;

    public ConsoleApplication(ContactService service, FileContactSaver saver) {
        this.service = service;
        this.saver = saver;
    }

    @Override
    public void start() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("""
                    1 — Показать контакты
                    2 — Добавить контакт
                    3 — Удалить контакт
                    4 — Сохранить в файл
                    0 — Выход
                    """);

            try {
                String command = scanner.nextLine();

                switch (command) {
                    case "1" -> service.getAll().forEach(System.out::println);
                    case "2" -> {
                        System.out.println("Введите: ФИО;телефон;email");
                        service.add(scanner.nextLine());
                    }
                    case "3" -> {
                        System.out.println("Введите email:");
                        service.remove(scanner.nextLine());
                    }
                    case "4" -> saver.saveToFile();
                    case "0" -> {
                        System.out.println("Пока 👋");
                        return;
                    }
                    default -> System.out.println("Неизвестная команда");
                }
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }
}

