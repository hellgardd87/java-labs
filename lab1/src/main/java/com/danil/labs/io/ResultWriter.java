package com.danil.labs.io;

import com.danil.labs.model.Character;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Stack;

public class ResultWriter {
    public static void write(Stack<Character> charactersNames, Path outputFilePath) {
        if (charactersNames.isEmpty()) {
            throw new IllegalArgumentException("Стек пуст");
        }
        try (BufferedWriter writer = Files.newBufferedWriter(outputFilePath)) {

            while (!charactersNames.isEmpty()) {
                writer.write(charactersNames.pop().toString());
                writer.newLine();
            }

        } catch (IOException e) {
            throw new RuntimeException("Ошибка записи в файл: " + e.getMessage());
        }
    }
}
