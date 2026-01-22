package j$.nio.file;

import j$.nio.file.attribute.BasicFileAttributes;
import java.io.IOException;
/* renamed from: j$.nio.file.p  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0025p {
    private final EnumC0026q a;
    private final Path b;
    private final BasicFileAttributes c;
    private final IOException d;

    private C0025p(EnumC0026q enumC0026q, Path path, BasicFileAttributes basicFileAttributes, IOException iOException) {
        this.a = enumC0026q;
        this.b = path;
        this.c = basicFileAttributes;
        this.d = iOException;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final BasicFileAttributes a() {
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Path b() {
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final IOException c() {
        return this.d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final EnumC0026q d() {
        return this.a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0025p(EnumC0026q enumC0026q, Path path, BasicFileAttributes basicFileAttributes) {
        this(enumC0026q, path, basicFileAttributes, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0025p(EnumC0026q enumC0026q, Path path, IOException iOException) {
        this(enumC0026q, path, null, iOException);
    }
}
