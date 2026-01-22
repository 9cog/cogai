package j$.nio.file.spi;

import j$.desugar.sun.nio.fs.g;
import j$.nio.file.AbstractC0019j;
import j$.nio.file.C0014e;
import j$.nio.file.EnumC0002a;
import j$.nio.file.Files;
import j$.nio.file.InterfaceC0013d;
import j$.nio.file.LinkOption;
import j$.nio.file.Path;
import j$.nio.file.StandardOpenOption;
import j$.nio.file.attribute.BasicFileAttributes;
import j$.nio.file.attribute.FileAttributeView;
import j$.nio.file.attribute.m;
import j$.nio.file.x;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.DirectoryStream;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
/* loaded from: classes2.dex */
public abstract class d {
    private static final Set a = g.c(new Object[]{StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE});

    /* JADX INFO: Access modifiers changed from: protected */
    public d() {
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            securityManager.checkPermission(new RuntimePermission("fileSystemProvider"));
        }
    }

    public abstract void A(Path path, String str, Object obj, LinkOption... linkOptionArr);

    public abstract void a(Path path, EnumC0002a... enumC0002aArr);

    public abstract void b(Path path, Path path2, InterfaceC0013d... interfaceC0013dArr);

    public abstract void c(Path path, m... mVarArr);

    public abstract void d(Path path, Path path2);

    public abstract void e(Path path, Path path2, m... mVarArr);

    public abstract void f(Path path);

    public abstract boolean g(Path path);

    public abstract FileAttributeView h(Path path, Class cls, LinkOption... linkOptionArr);

    public abstract C0014e i(Path path);

    public abstract AbstractC0019j j(URI uri);

    public abstract Path k(URI uri);

    public abstract String l();

    public abstract boolean m(Path path);

    public abstract boolean n(Path path, Path path2);

    public abstract void o(Path path, Path path2, InterfaceC0013d... interfaceC0013dArr);

    public abstract j$.nio.channels.a p(Path path, Set set, ExecutorService executorService, m... mVarArr);

    public abstract SeekableByteChannel q(Path path, Set set, m... mVarArr);

    public abstract DirectoryStream r(Path path, DirectoryStream.Filter filter);

    public abstract FileChannel s(Path path, Set set, m... mVarArr);

    public AbstractC0019j t(Path path, Map map) {
        throw new UnsupportedOperationException();
    }

    public abstract AbstractC0019j u(URI uri, Map map);

    public InputStream v(Path path, x... xVarArr) {
        if (xVarArr.length > 0) {
            for (x xVar : xVarArr) {
                if (xVar == StandardOpenOption.APPEND || xVar == StandardOpenOption.WRITE) {
                    throw new UnsupportedOperationException("'" + String.valueOf(xVar) + "' not allowed");
                }
            }
        }
        return Channels.newInputStream(Files.b(path, xVarArr));
    }

    public OutputStream w(Path path, x... xVarArr) {
        Set set;
        if (xVarArr.length == 0) {
            set = a;
        } else {
            HashSet hashSet = new HashSet();
            for (x xVar : xVarArr) {
                if (xVar != StandardOpenOption.READ) {
                    hashSet.add(xVar);
                } else {
                    throw new IllegalArgumentException("READ not allowed");
                }
            }
            hashSet.add(StandardOpenOption.WRITE);
            set = hashSet;
        }
        return Channels.newOutputStream(q(path, set, new m[0]));
    }

    public abstract BasicFileAttributes x(Path path, Class cls, LinkOption... linkOptionArr);

    public abstract Map y(Path path, String str, LinkOption... linkOptionArr);

    public abstract Path z(Path path);
}
