package defpackage;

import j$.nio.file.FileVisitResult;
import j$.nio.file.Path;
import java.io.File;
import java.io.Serializable;
/* compiled from: PG */
/* renamed from: paj  reason: default package */
/* loaded from: classes.dex */
public final class paj implements Serializable, pah {
    public static final pah a;
    public static final pah b;
    private static final String c = Boolean.TRUE.toString();
    private static final long serialVersionUID = 8782512160909720199L;

    static {
        paj pajVar = new paj();
        a = pajVar;
        b = pajVar;
    }

    protected paj() {
    }

    @Override // defpackage.pah, defpackage.ozy
    public final FileVisitResult a(Path path) {
        return FileVisitResult.CONTINUE;
    }

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        return true;
    }

    @Override // j$.nio.file.PathMatcher
    public final /* synthetic */ boolean matches(Path path) {
        return obr.bm(this, path);
    }

    public final String toString() {
        return c;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        return true;
    }
}
