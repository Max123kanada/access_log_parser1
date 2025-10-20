import java.io.File;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int correctFileCount = 0;

        //бесконечный цикл
        while (true) {
            System.out.println("Введите путь к файлу: ");
            String path = scanner.nextLine();

             File file = new File(path);

             boolean fileExists = file.exists();

             boolean isDirectoty = file.isDirectory();

             if (!fileExists || isDirectoty){
                 if (!fileExists) {
                     System.out.println("Файл не существует: " + path);
                 } else {
                     System.out.println("Указанный путь ведет к папке, а не к файлу: " + path);
                 }
                 continue;
             }else {
                 correctFileCount++;
                 System.out.println("Путь указан верно");
                 System.out.println("Это файл номер " + correctFileCount);
             }
        }
    }
}