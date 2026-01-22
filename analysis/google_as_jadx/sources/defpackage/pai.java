package defpackage;

import j$.io.FileRetargetClass;
import j$.nio.file.FileVisitResult;
import j$.nio.file.Files;
import j$.nio.file.Path;
import java.io.File;
import java.io.Serializable;
/* compiled from: PG */
/* renamed from: pai  reason: default package */
/* loaded from: classes.dex */
public final class pai extends pag implements Serializable {
    private static final long serialVersionUID = 1;

    static {
        new pai();
    }

    protected pai() {
        super(FileVisitResult.CONTINUE, FileVisitResult.TERMINATE);
    }

    @Override // defpackage.pag, defpackage.pah, defpackage.ozy
    public final FileVisitResult a(Path path) {
        if (Files.isSymbolicLink(path)) {
            return this.a;
        }
        return this.b;
    }

    @Override // defpackage.pag, java.io.FileFilter
    public final boolean accept(File file) {
        return Files.isSymbolicLink(FileRetargetClass.toPath(file));
    }

    public pai(FileVisitResult fileVisitResult, FileVisitResult fileVisitResult2) {
        super(fileVisitResult, fileVisitResult2);
    }
}
