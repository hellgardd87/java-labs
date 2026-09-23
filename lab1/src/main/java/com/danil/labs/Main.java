package com.danil.labs;

import com.danil.labs.io.CsvReader;
import com.danil.labs.io.ResultWriter;
import com.danil.labs.model.Character;
import java.nio.file.Path;
import java.util.Stack;

public class Main {
    static void main(String[] args) {
        Path outputFile = Path.of("lab1", "output", "characters.txt");
        Path readingFilePath = Path.of("lab1", "src", "main", "resources", "characters.csv");

        Stack<Character> chars = CsvReader.read(readingFilePath);
        ResultWriter.write(chars, outputFile);
    }
}
