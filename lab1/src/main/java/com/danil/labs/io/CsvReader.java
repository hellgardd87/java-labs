package com.danil.labs.io;

import com.danil.labs.model.Character;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Stack;

public class CsvReader {

    public static Stack<Character> read(Path readingFilePath) {
        Stack<Character> charactersNames = new Stack<>();

        try (BufferedReader reader = Files.newBufferedReader(readingFilePath)) {
            String header = reader.readLine();
            if (header == null) {
                throw new IllegalArgumentException("Файл пуст");
            }

            String inputString;

            while ((inputString = reader.readLine()) != null) {
                String[] charactersInfo = inputString.split(",", -1);
                Character newCharacter = new Character(
                        Integer.parseInt(charactersInfo[0]),
                        charactersInfo[1],
                        charactersInfo[2],
                        charactersInfo[3],
                        charactersInfo[4],
                        charactersInfo[5],
                        charactersInfo[6],
                        charactersInfo[7],
                        charactersInfo[8]
                );
                charactersNames.push(newCharacter);
            }
            return charactersNames;
        } catch (IOException e) {
            throw new RuntimeException("Ошибка чтения файла: " + e.getMessage());
        }
    }
}
