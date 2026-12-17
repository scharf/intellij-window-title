package io.github.scharf.windowtitle;

import com.intellij.openapi.application.ApplicationManager;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.project.ProjectManager;
import com.intellij.openapi.vfs.newvfs.BulkFileListener;
import com.intellij.openapi.vfs.newvfs.events.VFileEvent;
import com.intellij.openapi.wm.WindowManager;
import com.intellij.openapi.wm.impl.FrameTitleBuilder;

import javax.swing.JFrame;
import java.nio.file.Path;
import java.util.List;

/** Puts a changed .idea/window-title into the window at once, not only at the next editor switch. */
public final class TitleFileListener implements BulkFileListener {
    @Override
    public void after(List<? extends VFileEvent> events) {
        for (VFileEvent event : events) {
            if (!event.getPath().endsWith("/" + WindowTitle.FILE)) {
                continue;
            }
            for (Project project : ProjectManager.getInstance().getOpenProjects()) {
                Path file = WindowTitle.file(project);
                if (file != null && file.toString().equals(event.getPath())) {
                    ApplicationManager.getApplication().invokeLater(() -> update(project));
                }
            }
        }
    }

    private static void update(Project project) {
        if (project.isDisposed()) {
            return;
        }
        JFrame frame = WindowManager.getInstance().getFrame(project);
        if (frame != null) {
            frame.setTitle(FrameTitleBuilder.getInstance().getProjectTitle(project));
        }
    }
}
