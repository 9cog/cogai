package defpackage;

import j$.nio.file.FileVisitResult;
import j$.nio.file.Files;
import j$.nio.file.LinkOption;
import j$.nio.file.Path;
import j$.nio.file.attribute.BasicFileAttributes;
import j$.util.Objects;
import java.io.IOException;
/* compiled from: PG */
/* renamed from: ozw  reason: default package */
/* loaded from: classes.dex */
public class ozw extends pad {
    public final ozu a;
    private final ozy b;
    private final ozy c;

    public ozw(ozu ozuVar) {
        pai paiVar = new pai(FileVisitResult.TERMINATE, FileVisitResult.CONTINUE);
        pah pahVar = paj.b;
        this.a = (ozu) Objects.requireNonNull(ozuVar, "pathCounter");
        this.b = (ozy) Objects.requireNonNull(paiVar, "fileFilter");
        this.c = (ozy) Objects.requireNonNull(pahVar, "dirFilter");
    }

    @Override // j$.nio.file.SimpleFileVisitor, j$.nio.file.FileVisitor
    /* renamed from: a */
    public FileVisitResult postVisitDirectory(Path path, IOException iOException) {
        this.a.b.b();
        return FileVisitResult.CONTINUE;
    }

    @Override // j$.nio.file.SimpleFileVisitor, j$.nio.file.FileVisitor
    /* renamed from: b */
    public FileVisitResult preVisitDirectory(Path path, BasicFileAttributes basicFileAttributes) {
        if (this.c.a(path) != FileVisitResult.CONTINUE) {
            return FileVisitResult.SKIP_SUBTREE;
        }
        return FileVisitResult.CONTINUE;
    }

    @Override // j$.nio.file.SimpleFileVisitor, j$.nio.file.FileVisitor
    /* renamed from: c */
    public FileVisitResult visitFile(Path path, BasicFileAttributes basicFileAttributes) {
        if (Files.exists(path, new LinkOption[0]) && this.b.a(path) == FileVisitResult.CONTINUE) {
            d(basicFileAttributes);
        }
        return FileVisitResult.CONTINUE;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void d(BasicFileAttributes basicFileAttributes) {
        this.a.c.b();
        this.a.a.a(basicFileAttributes.size());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ozw)) {
            return false;
        }
        return Objects.equals(this.a, ((ozw) obj).a);
    }

    public int hashCode() {
        return Objects.hash(this.a);
    }

    public final String toString() {
        return this.a.toString();
    }
}
