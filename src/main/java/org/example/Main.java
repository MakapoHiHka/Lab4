package org.example;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Main {
    public static void main(String[] args) {
        String fileName = "27882.txt";
        int s = 0;
        List<Integer> data = new ArrayList<>();

        // Получаем поток из classpath (папки resources)
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(Objects.requireNonNull(Main.class.getClassLoader().getResourceAsStream(fileName))))) {

            // Чтение первой строки для получения значения s
            String firstLine = reader.readLine();
            if (firstLine != null && !firstLine.isEmpty()) {
                String[] parts = firstLine.trim().split("\\s+");
                s = Integer.parseInt(parts[0]);
            } else {
                throw new FileReadException("fd");
            }

            // Чтение остальных строк
            String line;
            while ((line = reader.readLine()) != null) {
                String trimmed = line.trim();
                if (!trimmed.isEmpty()) {
                    String[] parts = trimmed.split("\\s+");
                    if (!parts[0].isEmpty()) {
                        data.add(Integer.parseInt(parts[0]));
                    }
                }
            }
        } catch (IOException e) {
            Debugger.log("Ошибка чтения файла: " + e.getMessage());
            return;
        } catch (NullPointerException e) {
            Debugger.log("Файл не найден в resources: " + e.getMessage());
            return;
        } catch (FileReadException e){
            Debugger.log("Ошибка чтения файла: " + e.getMessage());
            return;
        }

        // Сортировка данных
        Collections.sort(data);

        int summa = 0;
        int count = 0;

        // Первый проход: накопление суммы до превышения лимита s
        Debugger.log("Начинается накопление суммы до превышения лимита s");
        for (int i = 0; i < data.size(); i++) {
            if (summa + data.get(i) > s) {
                break;
            }
            summa += data.get(i);
            count++;
        }

        System.out.println(count);

        int zapas = s - summa;
        int itog = 0;

        // Второй проход: поиск максимального элемента для замены
        Debugger.log("Начинается поиск максимального элемента для замены");
        if (count > 0) {
            int lastAddedValue = data.get(count - 1);

            for (int i = 0; i < data.size(); i++) {
                if (data.get(i) - lastAddedValue <= zapas) {
                    itog = data.get(i);
                }
            }
            System.out.println(itog);
        } else {
            System.out.println(0);
        }
        Debugger.log("Программа завершена");
    }

    static class FileReadException extends Exception {
        public FileReadException(String message) {
            super(message);
        }
    }
}