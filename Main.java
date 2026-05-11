import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        try {

            FileWriter writer =
                    new FileWriter(
                            "test.txt"
                    );

            writer.write(
                    "Hello from Java!"
            );

            writer.close();

            System.out.println(
                    "Запись в файл выполнена"
            );

            FileReader reader =
                    new FileReader(
                            "test.txt"
                    );

            int c;

            System.out.println(
                    "\nЧтение из файла:"
            );

            while (
                    (c = reader.read())
                            != -1
            ) {

                System.out.print(
                        (char) c
                );
            }

            reader.close();

        } catch (IOException e) {

            System.out.println(
                    "Ошибка работы с файлом"
            );
        }
    }
}