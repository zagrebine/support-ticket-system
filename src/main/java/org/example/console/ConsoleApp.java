package org.example.console;

import org.example.model.Message;
import org.example.model.Ticket;
import org.example.model.User;
import org.example.service.AuthService;
import org.example.service.MessageService;
import org.example.service.TicketService;

import java.util.List;
import java.util.Scanner;

public class ConsoleApp {

    private final Scanner scanner;
    private final AuthService authService;
    private final TicketService ticketService;
    private final MessageService messageService;

    public ConsoleApp() {
        this.scanner = new Scanner(System.in);
        this.authService = new AuthService();
        this.ticketService = new TicketService();
        this.messageService = new MessageService();
    }

    // Запуск приложения
    public void start() {
        System.out.println("================================");
        System.out.println("   SUPPORT TICKET SYSTEM");
        System.out.println("================================");

        while (true) {
            System.out.println("\n1. Войти");
            System.out.println("2. Регистрация");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    login();
                    break;
                case "2":
                    register();
                    break;
                case "0":
                    System.out.println("До свидания!");
                    return;
                default:
                    System.out.println("Некорректный выбор");
            }
        }
    }

    // Регистрация
    private void register() {
        try {
            System.out.print("Введите email: ");
            String email = scanner.nextLine();

            System.out.print("Введите пароль: ");
            String password = scanner.nextLine();

            User user = authService.register(email, password);

            System.out.println("Регистрация прошла успешно!");
            System.out.println("Ваш аккаунт: " + user.getEmail());

        } catch (RuntimeException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    // Авторизация
    private void login() {
        System.out.print("Введите email: ");
        String email = scanner.nextLine();

        System.out.print("Введите пароль: ");
        String password = scanner.nextLine();

        User user = authService.login(email, password);

        if (user == null) {
            System.out.println("Неверный email или пароль");
            return;
        }

        System.out.println("Добро пожаловать, " + user.getEmail());

        if ("USER".equals(user.getRole())) {
            userMenu(user);
        } else if ("SUPPORT".equals(user.getRole())) {
            supportMenu(user);
        }
    }

    // Меню обычного пользователя
    private void userMenu(User user) {
        while (true) {
            System.out.println("\n========== МЕНЮ ПОЛЬЗОВАТЕЛЯ ==========");
            System.out.println("1. Создать заявку");
            System.out.println("2. Мои заявки");
            System.out.println("3. Открыть заявку и переписку");
            System.out.println("0. Выйти из аккаунта");
            System.out.print("Выберите действие: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    createTicket(user);
                    break;
                case "2":
                    showMyTickets(user);
                    break;
                case "3":
                    openTicket(user);
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Некорректный выбор");
            }
        }
    }

    // Создание заявки
    private void createTicket(User user) {
        try {
            System.out.print("Название заявки: ");
            String title = scanner.nextLine();

            System.out.print("Описание: ");
            String description = scanner.nextLine();

            System.out.println("Категории: HARDWARE, SOFTWARE, NETWORK, OTHER");
            System.out.print("Категория: ");
            String category = scanner.nextLine().trim().toUpperCase();

            System.out.println("Приоритеты: LOW, MEDIUM, HIGH, CRITICAL");
            System.out.print("Приоритет: ");
            String priority = scanner.nextLine().trim().toUpperCase();

            ticketService.createTicket(
                    user, title, description, category, priority
            );

            System.out.println("Заявка успешно создана!");

        } catch (RuntimeException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    // Просмотр своих заявок
    private void showMyTickets(User user) {
        try {
            List<Ticket> tickets = ticketService.getMyTickets(user);
            printTickets(tickets);
        } catch (RuntimeException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    // Меню сотрудника поддержки
    private void supportMenu(User user) {
        while (true) {
            System.out.println("\n========== МЕНЮ SUPPORT ==========");
            System.out.println("1. Все заявки");
            System.out.println("2. Мои назначенные заявки");
            System.out.println("3. Назначить сотрудника на заявку");
            System.out.println("4. Изменить статус заявки");
            System.out.println("5. Открыть заявку и переписку");
            System.out.println("0. Выйти из аккаунта");
            System.out.print("Выберите действие: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    showAllTickets(user);
                    break;
                case "2":
                    showAssignedTickets(user);
                    break;
                case "3":
                    assignSupport(user);
                    break;
                case "4":
                    updateTicketStatus(user);
                    break;
                case "5":
                    openTicket(user);
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Некорректный выбор");
            }
        }
    }

    // Просмотр всех заявок
    private void showAllTickets(User user) {
        try {
            List<Ticket> tickets = ticketService.getAllTickets(user);
            printTickets(tickets);
        } catch (RuntimeException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    // Просмотр назначенных заявок
    private void showAssignedTickets(User user) {
        try {
            List<Ticket> tickets = ticketService.getAssignedTickets(user);
            printTickets(tickets);
        } catch (RuntimeException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    // Вывод списка заявок
    private void printTickets(List<Ticket> tickets) {
        if (tickets.isEmpty()) {
            System.out.println("Заявок пока нет");
            return;
        }

        for (Ticket ticket : tickets) {
            System.out.println("--------------------------------");
            System.out.println("ID: " + ticket.getId());
            System.out.println("Название: " + ticket.getTitle());
            System.out.println("Категория: " + ticket.getCategory());
            System.out.println("Приоритет: " + ticket.getPriority());
            System.out.println("Статус: " + ticket.getStatus());
            System.out.println("Создана: " + ticket.getCreatedAt());
            System.out.println("Создатель ID: " + ticket.getCreatorId());
            System.out.println("Исполнитель ID: " + ticket.getAssigneeId());
        }

        System.out.println("--------------------------------");
    }

    // Назначение сотрудника
    private void assignSupport(User user) {
        try {
            System.out.print("Введите ID заявки: ");
            Long ticketId = Long.parseLong(scanner.nextLine());

            System.out.print("Введите ID сотрудника SUPPORT: ");
            Long supportId = Long.parseLong(scanner.nextLine());

            ticketService.assignSupport(user, ticketId, supportId);

            System.out.println("Сотрудник успешно назначен!");

        } catch (NumberFormatException e) {
            System.out.println("ID должен быть числом");
        } catch (RuntimeException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    // Изменение статуса заявки
    private void updateTicketStatus(User user) {
        try {
            System.out.print("Введите ID заявки: ");
            Long ticketId = Long.parseLong(scanner.nextLine());

            System.out.println("Статусы: OPEN, IN_PROGRESS, RESOLVED, CLOSED");
            System.out.print("Введите новый статус: ");
            String status = scanner.nextLine().trim().toUpperCase();

            ticketService.updateStatus(user, ticketId, status);

            System.out.println("Статус успешно изменён!");

        } catch (NumberFormatException e) {
            System.out.println("ID должен быть числом");
        } catch (RuntimeException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    // Открытие заявки и просмотр переписки
    private void openTicket(User user) {
        try {
            System.out.print("Введите ID заявки: ");
            Long ticketId = Long.parseLong(scanner.nextLine());

            Ticket ticket = ticketService.getTicketById(user, ticketId);

            System.out.println("\n========== ЗАЯВКА ==========");
            System.out.println("ID: " + ticket.getId());
            System.out.println("Название: " + ticket.getTitle());
            System.out.println("Описание: " + ticket.getDescription());
            System.out.println("Категория: " + ticket.getCategory());
            System.out.println("Приоритет: " + ticket.getPriority());
            System.out.println("Статус: " + ticket.getStatus());

            showMessages(user, ticketId);

            System.out.println("\n1. Отправить сообщение");
            System.out.println("0. Назад");
            System.out.print("Выберите действие: ");

            String choice = scanner.nextLine();

            if ("1".equals(choice)) {
                sendMessage(user, ticketId);
            }

        } catch (NumberFormatException e) {
            System.out.println("ID должен быть числом");
        } catch (RuntimeException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    // Просмотр сообщений
    private void showMessages(User user, Long ticketId) {
        try {
            List<Message> messages =
                    messageService.getMessages(user, ticketId);

            System.out.println("\n========== ПЕРЕПИСКА ==========");

            if (messages.isEmpty()) {
                System.out.println("Сообщений пока нет");
                return;
            }

            for (Message message : messages) {
                System.out.println("--------------------------------");
                System.out.println("Автор ID: " + message.getAuthorId());
                System.out.println("Дата: " + message.getCreatedAt());
                System.out.println(message.getContent());
            }

            System.out.println("--------------------------------");

        } catch (RuntimeException e) {
            System.out.println("Не удалось загрузить переписку: " + e.getMessage());
        }
    }

    // Отправка сообщения
    private void sendMessage(User user, Long ticketId) {
        try {
            System.out.print("Введите сообщение: ");
            String content = scanner.nextLine();

            messageService.sendMessage(user, ticketId, content);

            System.out.println("Сообщение отправлено!");

        } catch (RuntimeException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
