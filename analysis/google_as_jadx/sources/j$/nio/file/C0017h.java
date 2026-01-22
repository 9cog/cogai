package j$.nio.file;

import java.nio.file.FileSystem;
import java.nio.file.WatchService;
import java.nio.file.attribute.UserPrincipalLookupService;
import java.nio.file.spi.FileSystemProvider;
import java.util.Set;
/* renamed from: j$.nio.file.h */
/* loaded from: classes2.dex */
public final /* synthetic */ class C0017h extends AbstractC0019j {
    public final /* synthetic */ FileSystem a;

    private C0017h(FileSystem fileSystem) {
        this.a = fileSystem;
    }

    public static /* synthetic */ AbstractC0019j F(FileSystem fileSystem) {
        if (fileSystem == null) {
            return null;
        }
        return fileSystem instanceof C0018i ? ((C0018i) fileSystem).a : new C0017h(fileSystem);
    }

    @Override // j$.nio.file.AbstractC0019j
    public final /* synthetic */ j$.nio.file.attribute.G A() {
        UserPrincipalLookupService userPrincipalLookupService;
        userPrincipalLookupService = this.a.getUserPrincipalLookupService();
        return j$.nio.file.attribute.G.a(userPrincipalLookupService);
    }

    @Override // j$.nio.file.AbstractC0019j
    public final /* synthetic */ boolean B() {
        boolean isReadOnly;
        isReadOnly = this.a.isReadOnly();
        return isReadOnly;
    }

    @Override // j$.nio.file.AbstractC0019j
    public final /* synthetic */ S C() {
        WatchService newWatchService;
        newWatchService = this.a.newWatchService();
        return S.j(newWatchService);
    }

    @Override // j$.nio.file.AbstractC0019j
    public final /* synthetic */ j$.nio.file.spi.d D() {
        FileSystemProvider provider;
        provider = this.a.provider();
        return j$.nio.file.spi.b.B(provider);
    }

    @Override // j$.nio.file.AbstractC0019j
    public final /* synthetic */ Set E() {
        Set supportedFileAttributeViews;
        supportedFileAttributeViews = this.a.supportedFileAttributeViews();
        return supportedFileAttributeViews;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        this.a.close();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        FileSystem fileSystem = this.a;
        if (obj instanceof C0017h) {
            obj = ((C0017h) obj).a;
        }
        return fileSystem.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.a.hashCode();
    }

    @Override // j$.nio.file.AbstractC0019j
    public final /* synthetic */ boolean isOpen() {
        boolean isOpen;
        isOpen = this.a.isOpen();
        return isOpen;
    }

    @Override // j$.nio.file.AbstractC0019j
    public final /* synthetic */ Iterable j() {
        Iterable fileStores;
        fileStores = this.a.getFileStores();
        return fileStores;
    }

    @Override // j$.nio.file.AbstractC0019j
    public final /* synthetic */ Path p(String str, String[] strArr) {
        java.nio.file.Path path;
        path = this.a.getPath(str, strArr);
        return B.o(path);
    }

    @Override // j$.nio.file.AbstractC0019j
    public final /* synthetic */ PathMatcher t(String str) {
        java.nio.file.PathMatcher pathMatcher;
        pathMatcher = this.a.getPathMatcher(str);
        return I.a(pathMatcher);
    }

    @Override // j$.nio.file.AbstractC0019j
    public final Iterable u() {
        Iterable rootDirectories;
        rootDirectories = this.a.getRootDirectories();
        return new G(rootDirectories);
    }

    @Override // j$.nio.file.AbstractC0019j
    public final /* synthetic */ String x() {
        String separator;
        separator = this.a.getSeparator();
        return separator;
    }
}
