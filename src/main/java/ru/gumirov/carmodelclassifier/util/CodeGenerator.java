package ru.gumirov.carmodelclassifier.util;

import java.text.*;
import java.util.*;
import java.util.function.*;

import org.springframework.stereotype.*;

@Component
public class CodeGenerator {

    private static final Map<Character, String> TRANSLIT_MAP = Map.ofEntries(
        Map.entry('А', "A"), Map.entry('Б', "B"), Map.entry('В', "V"),
        Map.entry('Г', "G"), Map.entry('Д', "D"), Map.entry('Е', "E"),
        Map.entry('Ё', "E"), Map.entry('Ж', "ZH"), Map.entry('З', "Z"),
        Map.entry('И', "I"), Map.entry('Й', "Y"), Map.entry('К', "K"),
        Map.entry('Л', "L"), Map.entry('М', "M"), Map.entry('Н', "N"),
        Map.entry('О', "O"), Map.entry('П', "P"), Map.entry('Р', "R"),
        Map.entry('С', "S"), Map.entry('Т', "T"), Map.entry('У', "U"),
        Map.entry('Ф', "F"), Map.entry('Х', "H"), Map.entry('Ц', "TS"),
        Map.entry('Ч', "CH"), Map.entry('Ш', "SH"), Map.entry('Щ', "SCH"),
        Map.entry('Ъ', ""), Map.entry('Ы', "Y"), Map.entry('Ь', ""),
        Map.entry('Э', "E"), Map.entry('Ю', "YU"), Map.entry('Я', "YA")
    );

    public String generate(String name, Predicate<String> existsByCode) {
        String baseCode = toCode(name);

        String code = baseCode;
        int counter = 2;

        while (existsByCode.test(code)) {
            code = baseCode + "_" + counter;
            counter++;
        }

        return code;
    }

    public String toCode(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name не может быть пустым для генерации code");
        }

        String transliterated = transliterate(name);

        String normalized = Normalizer.normalize(transliterated, Normalizer.Form.NFD)
            .replaceAll("\\p{M}", "");

        String code = normalized
            .replaceAll("[^a-zA-Z0-9 ]", "")
            .trim()
            .replaceAll("\\s+", "_")
            .toUpperCase(Locale.ROOT);

        if (code.isBlank()) {
            throw new IllegalArgumentException("Не удалось сгенерировать code из name: " + name);
        }

        return code;
    }

    private String transliterate(String value) {
        StringBuilder result = new StringBuilder();

        for (char ch : value.toUpperCase(Locale.ROOT).toCharArray()) {
            result.append(TRANSLIT_MAP.getOrDefault(ch, String.valueOf(ch)));
        }

        return result.toString();
    }

}
