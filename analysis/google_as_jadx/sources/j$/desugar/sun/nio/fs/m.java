package j$.desugar.sun.nio.fs;

import j$.nio.channels.DesugarChannels;
import j$.nio.file.AbstractC0019j;
import j$.nio.file.C0014e;
import j$.nio.file.EnumC0002a;
import j$.nio.file.Files;
import j$.nio.file.InterfaceC0013d;
import j$.nio.file.K;
import j$.nio.file.LinkOption;
import j$.nio.file.Path;
import j$.nio.file.StandardOpenOption;
import j$.nio.file.attribute.BasicFileAttributes;
import j$.nio.file.attribute.FileAttributeView;
import j$.nio.file.attribute.InterfaceC0007e;
import j$.nio.file.attribute.x;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.URI;
import java.nio.channels.FileChannel;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.DirectoryStream;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.FileSystemAlreadyExistsException;
import java.nio.file.NoSuchFileException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
/* loaded from: classes2.dex */
public final class m extends j$.nio.file.spi.d {
    private final String b;
    private final String c = "/";
    private volatile i d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(String str) {
        this.b = str;
    }

    private static void E(URI uri) {
        if (uri.getScheme().equalsIgnoreCase("file")) {
            if (uri.getRawAuthority() == null) {
                String path = uri.getPath();
                if (path != null) {
                    if (path.equals("/")) {
                        if (uri.getRawQuery() == null) {
                            if (uri.getRawFragment() == null) {
                                return;
                            }
                            throw new IllegalArgumentException("Fragment component present");
                        }
                        throw new IllegalArgumentException("Query component present");
                    }
                    throw new IllegalArgumentException("Path component should be '/'");
                }
                throw new IllegalArgumentException("Path component is undefined");
            }
            throw new IllegalArgumentException("Authority component present");
        }
        throw new IllegalArgumentException("URI does not match this provider");
    }

    private static boolean F(InterfaceC0013d[] interfaceC0013dArr, K k) {
        for (InterfaceC0013d interfaceC0013d : interfaceC0013dArr) {
            if (interfaceC0013d == k) {
                return true;
            }
        }
        return false;
    }

    @Override // j$.nio.file.spi.d
    public final void A(Path path, String str, Object obj, LinkOption... linkOptionArr) {
        int indexOf = str.indexOf(":");
        if (indexOf != -1) {
            String substring = str.substring(0, indexOf);
            if ("basic".equals(substring)) {
                str = str.substring(indexOf + 1);
            } else {
                throw new UnsupportedOperationException("Requested attribute type for: " + substring + " is not available.");
            }
        }
        b bVar = new b(path);
        if (str.equals("lastModifiedTime")) {
            bVar.a((x) obj, null, null);
        } else if (str.equals("lastAccessTime")) {
            bVar.a(null, (x) obj, null);
        } else if (str.equals("creationTime")) {
            x xVar = (x) obj;
        } else {
            throw new IllegalArgumentException("'basic:" + str + "' not recognized");
        }
    }

    @Override // j$.nio.file.spi.d
    public final void a(Path path, EnumC0002a... enumC0002aArr) {
        boolean canRead;
        File file = path.toFile();
        if (file.exists()) {
            boolean z = true;
            for (EnumC0002a enumC0002a : enumC0002aArr) {
                int i = j.a[enumC0002a.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            canRead = file.canExecute();
                        }
                    } else {
                        canRead = file.canWrite();
                    }
                } else {
                    canRead = file.canRead();
                }
                z &= canRead;
            }
            if (z) {
                return;
            }
            throw new IOException(String.format("Unable to access file %s", path));
        }
        throw new NoSuchFileException(path.toString());
    }

    @Override // j$.nio.file.spi.d
    public final void b(Path path, Path path2, InterfaceC0013d... interfaceC0013dArr) {
        if (!F(interfaceC0013dArr, K.REPLACE_EXISTING) && Files.exists(path2, new LinkOption[0])) {
            throw new FileAlreadyExistsException(path2.toString());
        }
        if (!F(interfaceC0013dArr, K.ATOMIC_MOVE)) {
            FileInputStream fileInputStream = new FileInputStream(path.toFile());
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(path2.toFile());
                byte[] bArr = new byte[8192];
                while (true) {
                    int read = fileInputStream.read(bArr, 0, 8192);
                    if (read >= 0) {
                        fileOutputStream.write(bArr, 0, read);
                    } else {
                        fileOutputStream.close();
                        fileInputStream.close();
                        return;
                    }
                }
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } else {
            throw new UnsupportedOperationException("Unsupported copy option");
        }
    }

    @Override // j$.nio.file.spi.d
    public final void c(Path path, j$.nio.file.attribute.m... mVarArr) {
        if (path.getParent() != null && !Files.exists(path.getParent(), new LinkOption[0])) {
            throw new NoSuchFileException(path.toString());
        }
        if (path.toFile().mkdirs()) {
            return;
        }
        throw new FileAlreadyExistsException(path.toString());
    }

    @Override // j$.nio.file.spi.d
    public final void d(Path path, Path path2) {
        throw new UnsupportedOperationException();
    }

    @Override // j$.nio.file.spi.d
    public final void e(Path path, Path path2, j$.nio.file.attribute.m... mVarArr) {
        throw new UnsupportedOperationException();
    }

    @Override // j$.nio.file.spi.d
    public final void f(Path path) {
        try {
            a(path, new EnumC0002a[0]);
            path.toFile().delete();
        } catch (IOException unused) {
            throw new NoSuchFileException(path.toString());
        }
    }

    @Override // j$.nio.file.spi.d
    public final boolean g(Path path) {
        return path.toFile().delete();
    }

    @Override // j$.nio.file.spi.d
    public final FileAttributeView h(Path path, Class cls, LinkOption... linkOptionArr) {
        cls.getClass();
        if (cls == InterfaceC0007e.class) {
            return (FileAttributeView) cls.cast(new b(path));
        }
        return null;
    }

    @Override // j$.nio.file.spi.d
    public final C0014e i(Path path) {
        throw new SecurityException("getFileStore");
    }

    @Override // j$.nio.file.spi.d
    public final AbstractC0019j j(URI uri) {
        E(uri);
        i iVar = this.d;
        if (iVar == null) {
            synchronized (this) {
                try {
                    iVar = this.d;
                    if (iVar == null) {
                        iVar = new i(this, this.b, this.c);
                        this.d = iVar;
                    }
                } finally {
                }
            }
        }
        return iVar;
    }

    @Override // j$.nio.file.spi.d
    public final Path k(URI uri) {
        return p.b(this.d, uri, this.b, this.c);
    }

    @Override // j$.nio.file.spi.d
    public final String l() {
        return "file";
    }

    @Override // j$.nio.file.spi.d
    public final boolean m(Path path) {
        return path.toFile().isHidden();
    }

    @Override // j$.nio.file.spi.d
    public final boolean n(Path path, Path path2) {
        if (path.equals(path2)) {
            return true;
        }
        a(path, new EnumC0002a[0]);
        a(path2, new EnumC0002a[0]);
        return path.toFile().equals(path2.toFile());
    }

    @Override // j$.nio.file.spi.d
    public final void o(Path path, Path path2, InterfaceC0013d... interfaceC0013dArr) {
        if (!F(interfaceC0013dArr, K.REPLACE_EXISTING) && Files.exists(path2, new LinkOption[0])) {
            throw new FileAlreadyExistsException(path2.toString());
        }
        if (!F(interfaceC0013dArr, K.COPY_ATTRIBUTES)) {
            path.toFile().renameTo(path2.toFile());
            return;
        }
        throw new UnsupportedOperationException("Unsupported copy option");
    }

    @Override // j$.nio.file.spi.d
    public final j$.nio.channels.a p(Path path, Set set, ExecutorService executorService, j$.nio.file.attribute.m... mVarArr) {
        throw new UnsupportedOperationException();
    }

    @Override // j$.nio.file.spi.d
    public final SeekableByteChannel q(Path path, Set set, j$.nio.file.attribute.m... mVarArr) {
        return s(path, set, mVarArr);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.nio.file.DirectoryStream, j$.desugar.sun.nio.fs.k, java.lang.Object] */
    @Override // j$.nio.file.spi.d
    public final DirectoryStream r(Path path, DirectoryStream.Filter filter) {
        ?? obj = new Object();
        obj.a = new l(this, path, filter);
        return obj;
    }

    @Override // j$.nio.file.spi.d
    public final FileChannel s(Path path, Set set, j$.nio.file.attribute.m... mVarArr) {
        String str;
        if (!path.toFile().isDirectory()) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((j$.nio.file.x) it.next()).getClass();
            }
            if (path.toFile().exists()) {
                if (set.contains(StandardOpenOption.CREATE_NEW) && set.contains(StandardOpenOption.WRITE)) {
                    throw new FileAlreadyExistsException(path.toString());
                }
            } else if (!set.contains(StandardOpenOption.CREATE) && !set.contains(StandardOpenOption.CREATE_NEW)) {
                throw new NoSuchFileException(path.toString());
            }
            if (set.contains(StandardOpenOption.READ) && set.contains(StandardOpenOption.APPEND)) {
                throw new IllegalArgumentException("READ + APPEND not allowed");
            }
            StandardOpenOption standardOpenOption = StandardOpenOption.APPEND;
            if (set.contains(standardOpenOption) && set.contains(StandardOpenOption.TRUNCATE_EXISTING)) {
                throw new IllegalArgumentException("APPEND + TRUNCATE_EXISTING not allowed");
            }
            File file = path.toFile();
            StandardOpenOption standardOpenOption2 = StandardOpenOption.WRITE;
            if (!set.contains(standardOpenOption2) && !set.contains(standardOpenOption)) {
                str = "r";
            } else if (set.contains(StandardOpenOption.SYNC)) {
                str = "rws";
            } else if (set.contains(StandardOpenOption.DSYNC)) {
                str = "rwd";
            } else {
                str = "rw";
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, str);
            if (set.contains(StandardOpenOption.TRUNCATE_EXISTING) && set.contains(standardOpenOption2)) {
                randomAccessFile.setLength(0L);
            }
            if (!set.contains(standardOpenOption) && !set.contains(StandardOpenOption.DELETE_ON_CLOSE)) {
                return DesugarChannels.convertMaybeLegacyFileChannelFromLibrary(randomAccessFile.getChannel());
            }
            return e.j(DesugarChannels.convertMaybeLegacyFileChannelFromLibrary(randomAccessFile.getChannel()), set, path);
        }
        throw new UnsupportedOperationException("The desugar library does not support creating a file channel on a directory: ".concat(String.valueOf(path)));
    }

    @Override // j$.nio.file.spi.d
    public final AbstractC0019j u(URI uri, Map map) {
        E(uri);
        throw new FileSystemAlreadyExistsException();
    }

    @Override // j$.nio.file.spi.d
    public final BasicFileAttributes x(Path path, Class cls, LinkOption... linkOptionArr) {
        if (cls == BasicFileAttributes.class) {
            return (BasicFileAttributes) cls.cast(((InterfaceC0007e) h(path, InterfaceC0007e.class, linkOptionArr)).readAttributes());
        }
        throw new UnsupportedOperationException();
    }

    @Override // j$.nio.file.spi.d
    public final Map y(Path path, String str, LinkOption... linkOptionArr) {
        String[] split;
        int indexOf = str.indexOf(":");
        if (indexOf == -1) {
            split = str.split(",");
        } else {
            String substring = str.substring(0, indexOf);
            if ("basic".equals(substring)) {
                split = str.substring(indexOf + 1).split(",");
            } else {
                throw new UnsupportedOperationException("Requested attribute type for: " + substring + " is not available.");
            }
        }
        b bVar = new b(path);
        a b = a.b(b.b, split);
        BasicFileAttributes readAttributes = bVar.readAttributes();
        if (b.c("size")) {
            b.a(Long.valueOf(((c) readAttributes).size()), "size");
        }
        if (b.c("creationTime")) {
            b.a(((c) readAttributes).creationTime(), "creationTime");
        }
        if (b.c("lastAccessTime")) {
            b.a(((c) readAttributes).lastAccessTime(), "lastAccessTime");
        }
        if (b.c("lastModifiedTime")) {
            b.a(((c) readAttributes).lastModifiedTime(), "lastModifiedTime");
        }
        if (b.c("fileKey")) {
            b.a(((c) readAttributes).fileKey(), "fileKey");
        }
        if (b.c("isDirectory")) {
            b.a(Boolean.valueOf(((c) readAttributes).isDirectory()), "isDirectory");
        }
        if (b.c("isRegularFile")) {
            b.a(Boolean.valueOf(((c) readAttributes).isRegularFile()), "isRegularFile");
        }
        if (b.c("isSymbolicLink")) {
            b.a(Boolean.valueOf(((c) readAttributes).isSymbolicLink()), "isSymbolicLink");
        }
        if (b.c("isOther")) {
            b.a(Boolean.valueOf(((c) readAttributes).isOther()), "isOther");
        }
        return b.d();
    }

    @Override // j$.nio.file.spi.d
    public final Path z(Path path) {
        return new o(this.d, path.toFile().getCanonicalPath(), this.b, this.c);
    }
}
