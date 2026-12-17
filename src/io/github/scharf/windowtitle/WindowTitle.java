package io.github.scharf.windowtitle;

import com.intellij.openapi.project.Project;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** Reads the window title a project wants from its .idea/window-title file. */
final class WindowTitle {
    static final String FILE = ".idea/window-title";

    private WindowTitle() {
    }

    static Path file(Project project) {
        String base = project.getBasePath();
        return base == null ? null : Path.of(base, FILE);
    }

    /** The first line of the file, or null when the file is missing or empty. */
    static String read(Project project) {
        Path file = file(project);
        if (file == null) {
            return null;
        }
        try {
            String title = Files.readString(file).strip().lines().findFirst().orElse("").strip();
            return title.isEmpty() ? null : title;
        } catch (IOException e) {
            return null;
        }
    }
}
