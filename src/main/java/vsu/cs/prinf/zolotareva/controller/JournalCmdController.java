package vsu.cs.prinf.zolotareva.controller;

import vsu.cs.prinf.zolotareva.model.Group;
import vsu.cs.prinf.zolotareva.model.Student;
import vsu.cs.prinf.zolotareva.service.JournalService;

import java.util.List;
import java.util.Scanner;
import java.util.UUID;

public class JournalCmdController {
    private final Scanner scanner;
    private final JournalService journalService;

    public JournalCmdController(Scanner scanner, JournalService journalService) {
        this.scanner = scanner;
        this.journalService = journalService;
    }

    public void run() {
        while (true) {
            System.out.println("Журнал информатики");
            System.out.println("1. Создать группу");
            System.out.println("2. Удалить группу");
            System.out.println("3. Показать все группы");
            System.out.println("4. Добавить студента в группу");
            System.out.println("5. Удалить студента");
            System.out.println("6. Показать студентов в группе");
            System.out.println("0. Выход");
            System.out.println("Выберите действие: ");

            String command = scanner.nextLine();

            try {
                switch (command) {
                    case "1":
                        createGroup();
                        break;
                    case "2":
                        deleteGroup();
                        break;
                    case "3":
                        showAllGroups();
                        break;
                    case "4":
                        createStudent();
                        break;
                    case "5":
                        deleteStudent();
                        break;
                    case "6":
                        showStudentsByGroup();
                        break;
                    case "0":
                        System.out.println("Выход");
                        return;
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void createGroup() {
        System.out.println("Введите номер курса: ");
        int course = Integer.parseInt(scanner.nextLine());
        System.out.println("Введите номер группы: ");
        int number = Integer.parseInt(scanner.nextLine());
        Group group = journalService.createGroup(course, number);
        System.out.println("Группа создана. Id: " + group.id());
    }

    private void deleteGroup() {
        System.out.println("Введите идентификатор группы: ");
        UUID uuid = getUUID();
        if (journalService.deleteGroup(uuid)){
            System.out.println("Успешно удалено с идентификатором Id = " + uuid);
        }
    }

    private void showAllGroups() {
        List<Group> all = journalService.getAllGroups();
        if (all.isEmpty()) {
            System.out.println("Журнал пуст");
            return;
        }

        all.stream().map(this::formatGroup).forEach(System.out::println);
    }

    private void createStudent() {
        System.out.println("Введите Id группы");
        UUID groupId = getUUID();
        System.out.println("Введите фамилию: ");
        String lastName = scanner.nextLine();
        System.out.println("Введите имя: ");
        String firstName = scanner.nextLine();
        Student s = journalService.createStudent(groupId, lastName, firstName);
        System.out.println("Студент добавлен с Id: " + s.id());
    }

    private void deleteStudent() {
        System.out.println("Введите Id студента: ");
        UUID studentId = getUUID();
        journalService.deleteStudent(studentId);
        System.out.println("Студент удален");
    }

    private void showStudentsByGroup() {
        System.out.println("Введите Id группы: ");
        UUID groupId = getUUID();
        List<Student> all = journalService.getStudentsByGroup(groupId);
        if (all.isEmpty()){
            System.out.println("В этой группе нет студентов");
            return;
        }
        all.stream().map(this::formatStudent).forEach(System.out::println);
    }

    private UUID getUUID() {
        while (true) {
            String id = scanner.nextLine();
            try {
                return UUID.fromString(id);
            } catch (Exception e) {
                System.out.println("Неправильно указан идентификатор");
            }
        }
    }

    private String formatGroup(Group group){
        return "Id: " + group.id() + " Курс: " + group.courseNumber() + " Группа:" + group.groupNumber();
    }

    private String formatStudent(Student student){
        return "Id: " + student.id() + " " + student.lastName() + " " + student.firstName();
    }
}