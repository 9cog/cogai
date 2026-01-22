package defpackage;

import j$.nio.file.FileVisitResult;
import j$.nio.file.FileVisitor;
import j$.nio.file.Path;
import j$.nio.file.SimpleFileVisitor;
import java.io.IOException;
/* compiled from: PG */
/* renamed from: pad  reason: default package */
/* loaded from: classes.dex */
public class pad extends SimpleFileVisitor implements FileVisitor {
    private final pac a = new pac(this);

    @Override // j$.nio.file.SimpleFileVisitor, j$.nio.file.FileVisitor
    public final /* synthetic */ FileVisitResult visitFileFailed(Object obj, IOException iOException) {
        return super.visitFileFailed((Path) obj, iOException);
    }
}
