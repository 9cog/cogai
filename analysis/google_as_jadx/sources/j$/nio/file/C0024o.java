package j$.nio.file;

import java.nio.file.DirectoryStream;
import java.util.Iterator;
/* renamed from: j$.nio.file.o  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0024o {
    private final Path a;
    private final Object b;
    private final DirectoryStream c;
    private final Iterator d;
    private boolean e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0024o(Path path, Object obj, DirectoryStream directoryStream) {
        this.a = path;
        this.b = obj;
        this.c = directoryStream;
        this.d = directoryStream.iterator();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Path a() {
        return this.a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Iterator b() {
        return this.d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Object c() {
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void d() {
        this.e = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean e() {
        return this.e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final DirectoryStream f() {
        return this.c;
    }
}
