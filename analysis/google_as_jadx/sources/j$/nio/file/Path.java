package j$.nio.file;

import java.io.File;
import java.net.URI;
import java.util.Iterator;
/* loaded from: classes2.dex */
public interface Path extends Comparable<Path>, Iterable<Path> {

    /* renamed from: j$.nio.file.Path$-CC  reason: invalid class name */
    /* loaded from: classes2.dex */
    public final /* synthetic */ class CC {
        public static Iterator a(j$.desugar.sun.nio.fs.o oVar) {
            return new y(oVar);
        }

        public static Path of(String str, String... strArr) {
            return AbstractC0021l.a.p(str, strArr);
        }
    }

    boolean C(Path path);

    boolean H(Path path);

    Path L(Path path);

    Q M(S s, O... oArr);

    Path b0(Path path);

    boolean endsWith(String str);

    boolean equals(Object obj);

    Path getFileName();

    AbstractC0019j getFileSystem();

    Path getName(int i);

    int getNameCount();

    Path getParent();

    Path getRoot();

    boolean isAbsolute();

    Iterator iterator();

    Path normalize();

    Q p(S s, O[] oArr, P... pArr);

    Path resolve(String str);

    Path resolveSibling(String str);

    boolean startsWith(String str);

    Path subpath(int i, int i2);

    Path t(Path path);

    Path toAbsolutePath();

    File toFile();

    String toString();

    URI toUri();

    Path u(LinkOption... linkOptionArr);

    int x(Path path);
}
