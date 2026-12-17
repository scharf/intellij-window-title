package io.github.scharf.windowtitle;

import com.intellij.openapi.project.Project;
import com.intellij.openapi.startup.ProjectActivity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.plugins.terminal.TerminalProjectOptionsProvider;

/**
 * Starts terminals in the project folder. IntelliJ otherwise guesses a
 * content root, and with a second root (the shared .scratch) it may
 * pick that one.
 */
public final class TerminalStartDir implements ProjectActivity {
    @Override
    public Object execute(Project project, Continuation<? super Unit> continuation) {
        String base = project.getBasePath();
        if (base != null) {
            TerminalProjectOptionsProvider.getInstance(project).setStartingDirectory(base);
        }
        return Unit.INSTANCE;
    }
}
