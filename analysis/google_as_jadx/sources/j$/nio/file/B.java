package j$.nio.file;

import j$.lang.Iterable$EL;
import j$.util.Spliterator;
import j$.util.a0;
import java.io.File;
import java.net.URI;
import java.nio.file.FileSystem;
import java.nio.file.WatchEvent;
import java.nio.file.WatchKey;
import java.nio.file.WatchService;
import java.util.Iterator;
import java.util.function.Consumer;
/* loaded from: classes2.dex */
public final /* synthetic */ class B implements Path, j$.lang.a {
    public final /* synthetic */ java.nio.file.Path a;

    private /* synthetic */ B(java.nio.file.Path path) {
        this.a = path;
    }

    public static /* synthetic */ Path o(java.nio.file.Path path) {
        if (path == null) {
            return null;
        }
        return path instanceof C ? ((C) path).a : new B(path);
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ boolean C(Path path) {
        boolean startsWith;
        startsWith = this.a.startsWith(C.o(path));
        return startsWith;
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ boolean H(Path path) {
        boolean endsWith;
        endsWith = this.a.endsWith(C.o(path));
        return endsWith;
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ Path L(Path path) {
        java.nio.file.Path resolveSibling;
        resolveSibling = this.a.resolveSibling(C.o(path));
        return o(resolveSibling);
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ Q M(S s, O[] oArr) {
        WatchService watchService;
        WatchKey register;
        java.nio.file.Path path = this.a;
        if (s == null) {
            watchService = null;
        } else {
            watchService = s.a;
        }
        register = path.register(watchService, AbstractC0022m.m(oArr));
        return Q.a(register);
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ Path b0(Path path) {
        java.nio.file.Path relativize;
        relativize = this.a.relativize(C.o(path));
        return o(relativize);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Path path) {
        int compareTo;
        compareTo = this.a.compareTo((java.nio.file.Path) AbstractC0022m.b(path));
        return compareTo;
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ boolean endsWith(String str) {
        boolean endsWith;
        endsWith = this.a.endsWith(str);
        return endsWith;
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ boolean equals(Object obj) {
        java.nio.file.Path path = this.a;
        if (obj instanceof B) {
            obj = ((B) obj).a;
        }
        return path.equals(obj);
    }

    @Override // java.lang.Iterable, j$.lang.a
    public final /* synthetic */ void forEach(Consumer consumer) {
        Iterable$EL.forEach(this.a, consumer);
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ Path getFileName() {
        java.nio.file.Path fileName;
        fileName = this.a.getFileName();
        return o(fileName);
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ AbstractC0019j getFileSystem() {
        FileSystem fileSystem;
        fileSystem = this.a.getFileSystem();
        return C0017h.F(fileSystem);
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ Path getName(int i) {
        java.nio.file.Path name;
        name = this.a.getName(i);
        return o(name);
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ int getNameCount() {
        int nameCount;
        nameCount = this.a.getNameCount();
        return nameCount;
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ Path getParent() {
        java.nio.file.Path parent;
        parent = this.a.getParent();
        return o(parent);
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ Path getRoot() {
        java.nio.file.Path root;
        root = this.a.getRoot();
        return o(root);
    }

    public final /* synthetic */ int hashCode() {
        return this.a.hashCode();
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ boolean isAbsolute() {
        boolean isAbsolute;
        isAbsolute = this.a.isAbsolute();
        return isAbsolute;
    }

    @Override // j$.nio.file.Path, java.lang.Iterable
    public final Iterator iterator() {
        Iterator it;
        it = this.a.iterator();
        return new H(it);
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ Path normalize() {
        java.nio.file.Path normalize;
        normalize = this.a.normalize();
        return o(normalize);
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ Q p(S s, O[] oArr, P[] pArr) {
        WatchService watchService;
        WatchKey register;
        WatchEvent.Modifier modifier;
        java.nio.file.Path path = this.a;
        WatchEvent.Modifier[] modifierArr = null;
        if (s == null) {
            watchService = null;
        } else {
            watchService = s.a;
        }
        WatchEvent.Kind[] m = AbstractC0022m.m(oArr);
        if (pArr != null) {
            int length = pArr.length;
            WatchEvent.Modifier[] modifierArr2 = new WatchEvent.Modifier[length];
            for (int i = 0; i < length; i++) {
                P p = pArr[i];
                if (p == null) {
                    modifier = null;
                } else {
                    modifier = p.a;
                }
                modifierArr2[i] = modifier;
            }
            modifierArr = modifierArr2;
        }
        register = path.register(watchService, m, modifierArr);
        return Q.a(register);
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ Path resolve(String str) {
        java.nio.file.Path resolve;
        resolve = this.a.resolve(str);
        return o(resolve);
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ Path resolveSibling(String str) {
        java.nio.file.Path resolveSibling;
        resolveSibling = this.a.resolveSibling(str);
        return o(resolveSibling);
    }

    @Override // java.lang.Iterable, j$.lang.a
    public final /* synthetic */ Spliterator spliterator() {
        java.util.Spliterator spliterator;
        spliterator = this.a.spliterator();
        return a0.a(spliterator);
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ boolean startsWith(String str) {
        boolean startsWith;
        startsWith = this.a.startsWith(str);
        return startsWith;
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ Path subpath(int i, int i2) {
        java.nio.file.Path subpath;
        subpath = this.a.subpath(i, i2);
        return o(subpath);
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ Path t(Path path) {
        java.nio.file.Path resolve;
        resolve = this.a.resolve(C.o(path));
        return o(resolve);
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ Path toAbsolutePath() {
        java.nio.file.Path absolutePath;
        absolutePath = this.a.toAbsolutePath();
        return o(absolutePath);
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ File toFile() {
        File file;
        file = this.a.toFile();
        return file;
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ String toString() {
        String path;
        path = this.a.toString();
        return path;
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ URI toUri() {
        URI uri;
        uri = this.a.toUri();
        return uri;
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ Path u(LinkOption[] linkOptionArr) {
        java.nio.file.Path realPath;
        realPath = this.a.toRealPath(AbstractC0022m.l(linkOptionArr));
        return o(realPath);
    }

    @Override // j$.nio.file.Path
    public final /* synthetic */ int x(Path path) {
        int compareTo;
        compareTo = this.a.compareTo(C.o(path));
        return compareTo;
    }
}
