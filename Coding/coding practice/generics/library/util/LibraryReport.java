package generics.library.util;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LibraryReport {
    private final List<String> lines = new ArrayList<>();

    public <U> LibraryReport(U[] arr) {
        lines.add("Report created at: " + LocalDate.now());
        if (arr != null) {
            lines.add("Component type: " + arr.getClass().getComponentType());
            for (U u : arr) {
                lines.add(" - " + String.valueOf(u));
            }
        }
    }

    @Override public String toString() { return String.join("\n", lines); }
}
