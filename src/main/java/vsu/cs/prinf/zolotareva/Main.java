package vsu.cs.prinf.zolotareva;

import vsu.cs.prinf.zolotareva.controller.JournalCmdController;
import vsu.cs.prinf.zolotareva.repository.DatabaseConfig;
import vsu.cs.prinf.zolotareva.repository.DatabaseInitializer;
import vsu.cs.prinf.zolotareva.repository.GroupDatabaseRepository;
import vsu.cs.prinf.zolotareva.repository.GroupRepository;
import vsu.cs.prinf.zolotareva.repository.StudentDatabaseRepository;
import vsu.cs.prinf.zolotareva.repository.StudentRepository;
import vsu.cs.prinf.zolotareva.service.JournalService;

import javax.sql.DataSource;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, StandardCharsets.UTF_8));
        DataSource dataSource = DatabaseConfig.connectDB();

        DatabaseInitializer.initDB(dataSource);

        GroupRepository groupRepo = new GroupDatabaseRepository(dataSource);
        StudentRepository studentRepo = new StudentDatabaseRepository(dataSource);

        JournalService journalService = new JournalService(groupRepo, studentRepo);

        Scanner scanner = new Scanner(System.in);
        JournalCmdController controller = new JournalCmdController(scanner, journalService);

        controller.run();
    }
}