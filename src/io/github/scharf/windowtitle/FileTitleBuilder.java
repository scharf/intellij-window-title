package io.github.scharf.windowtitle;

import com.intellij.openapi.project.Project;
import com.intellij.openapi.vfs.VirtualFile;
import com.intellij.openapi.wm.impl.PlatformFrameTitleBuilder;
import kotlin.coroutines.Continuation;

/**
 * Uses the text of .idea/window-title as the whole window title.
 * IntelliJ asks for the project title when the frame opens and for the
 * file title whenever the editor changes, so both answer the same.
 * Without the file, IntelliJ's own title stays.
 */
public final class FileTitleBuilder extends PlatformFrameTitleBuilder {
    @Override
    public String getProjectTitle(Project project) {
        String title = WindowTitle.read(project);
        return title != null ? title : super.getProjectTitle(project);
    }

    @Override
    public String getFileTitle(Project project, VirtualFile file) {
        String title = WindowTitle.read(project);
        return title != null ? title : super.getFileTitle(project, file);
    }

    @Override
    public Object getFileTitleAsync(Project project, VirtualFile file, Continuation<? super String> continuation) {
        String title = WindowTitle.read(project);
        return title != null ? title : super.getFileTitleAsync(project, file, continuation);
    }
}
