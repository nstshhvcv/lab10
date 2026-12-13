package uis;

import java.util.ArrayList;
import java.util.List;

public class Report {
    private final String title;
    private final List<String> lines = new ArrayList<>();

    public Report(String title) {
        this.title = title;
    }

    public void addLine(String line) {
        lines.add(line);
    }

    // Расширение прецедента «Экспортировать отчёт в файл»
    public String exportToText() {
        StringBuilder sb = new StringBuilder(title).append(System.lineSeparator());
        for (String line : lines) {
            sb.append(line).append(System.lineSeparator());
        }
        return sb.toString();
    }
}
