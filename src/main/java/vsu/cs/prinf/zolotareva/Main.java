package vsu.cs.prinf.zolotareva;

import vsu.cs.prinf.zolotareva.controller.JournalCmdController;
import vsu.cs.prinf.zolotareva.repository.GroupRepository;
import vsu.cs.prinf.zolotareva.repository.GroupInMemoryRepository;
import vsu.cs.prinf.zolotareva.repository.StudentRepository;
import vsu.cs.prinf.zolotareva.repository.StudentInMemoryRepository;
import vsu.cs.prinf.zolotareva.service.JournalService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GroupRepository groupRepo = new GroupInMemoryRepository();
        StudentRepository studentRepo = new StudentInMemoryRepository();
        JournalService journalService = new JournalService(groupRepo, studentRepo);
        Scanner scanner = new Scanner(System.in);
        JournalCmdController controller = new JournalCmdController(scanner, journalService);
        controller.run();
    }
}