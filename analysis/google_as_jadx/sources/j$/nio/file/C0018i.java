package j$.nio.file;

import java.nio.file.FileSystem;
import java.nio.file.WatchService;
import java.nio.file.attribute.UserPrincipalLookupService;
import java.nio.file.spi.FileSystemProvider;
import java.util.Set;
/* renamed from: j$.nio.file.i */
/* loaded from: classes2.dex */
public final /* synthetic */ class C0018i extends FileSystem {
    public final /* synthetic */ AbstractC0019j a;

    private /* synthetic */ C0018i(AbstractC0019j abstractC0019j) {
        this.a = abstractC0019j;
    }

    public static /* synthetic */ FileSystem j(AbstractC0019j abstractC0019j) {
        if (abstractC0019j == null) {
            return null;
        }
        return abstractC0019j instanceof C0017h ? ((C0017h) abstractC0019j).a : new C0018i(abstractC0019j);
    }

    @Override // java.nio.file.FileSystem, java.io.Closeable, java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        this.a.close();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        AbstractC0019j abstractC0019j = this.a;
        if (obj instanceof C0018i) {
            obj = ((C0018i) obj).a;
        }
        return abstractC0019j.equals(obj);
    }

    @Override // java.nio.file.FileSystem
    public final /* synthetic */ Iterable getFileStores() {
        return this.a.j();
    }

    @Override // java.nio.file.FileSystem
    public final /* synthetic */ java.nio.file.Path getPath(String str, String[] strArr) {
        return C.o(this.a.p(str, strArr));
    }

    @Override // java.nio.file.FileSystem
    public final /* synthetic */ java.nio.file.PathMatcher getPathMatcher(String str) {
        return J.a(this.a.t(str));
    }

    @Override // java.nio.file.FileSystem
    public final Iterable getRootDirectories() {
        return new G(this.a.u());
    }

    @Override // java.nio.file.FileSystem
    public final /* synthetic */ String getSeparator() {
        return this.a.x();
    }

    @Override // java.nio.file.FileSystem
    public final /* synthetic */ UserPrincipalLookupService getUserPrincipalLookupService() {
        j$.nio.file.attribute.G A = this.a.A();
        int i = j$.nio.file.attribute.H.a;
        if (A == null) {
            return null;
        }
        return A.a;
    }

    public final /* synthetic */ int hashCode() {
        return this.a.hashCode();
    }

    @Override // java.nio.file.FileSystem
    public final /* synthetic */ boolean isOpen() {
        return this.a.isOpen();
    }

    @Override // java.nio.file.FileSystem
    public final /* synthetic */ boolean isReadOnly() {
        return this.a.B();
    }

    @Override // java.nio.file.FileSystem
    public final /* synthetic */ WatchService newWatchService() {
        S C = this.a.C();
        if (C == null) {
            return null;
        }
        return C.a;
    }

    @Override // java.nio.file.FileSystem
    public final /* synthetic */ FileSystemProvider provider() {
        return j$.nio.file.spi.c.a(this.a.D());
    }

    @Override // java.nio.file.FileSystem
    public final /* synthetic */ Set supportedFileAttributeViews() {
        return this.a.E();
    }
}
