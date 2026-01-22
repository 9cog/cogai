package j$.nio.file;

import j$.nio.file.attribute.BasicFileAttributes;
import j$.nio.file.attribute.FileAttributeView;
import j$.nio.file.attribute.PosixFileAttributes;
import j$.nio.file.attribute.PosixFilePermission;
import j$.util.Objects;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.Channels;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.DirectoryStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes2.dex */
public final class Files {
    static {
        j$.desugar.sun.nio.fs.g.c(new Object[]{StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE});
    }

    public static boolean a(Path path, Path path2) {
        return c(path).n(path, path2);
    }

    public static SeekableByteChannel b(Path path, x... xVarArr) {
        Set set;
        if (xVarArr.length == 0) {
            set = Collections.emptySet();
        } else {
            HashSet hashSet = new HashSet();
            Collections.addAll(hashSet, xVarArr);
            set = hashSet;
        }
        return c(path).q(path, set, new j$.nio.file.attribute.m[0]);
    }

    private static j$.nio.file.spi.d c(Path path) {
        return path.getFileSystem().D();
    }

    public static void delete(Path path) {
        c(path).f(path);
    }

    public static boolean deleteIfExists(Path path) {
        return c(path).g(path);
    }

    public static boolean exists(Path path, LinkOption... linkOptionArr) {
        if (linkOptionArr.length == 0) {
            c(path);
        }
        try {
            int length = linkOptionArr.length;
            int i = 0;
            boolean z = true;
            while (i < length) {
                LinkOption linkOption = linkOptionArr[i];
                if (linkOption == LinkOption.NOFOLLOW_LINKS) {
                    i++;
                    z = false;
                } else {
                    linkOption.getClass();
                    throw new AssertionError("Should not get here");
                }
            }
            if (z) {
                c(path).a(path, new EnumC0002a[0]);
            } else {
                readAttributes(path, BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
            }
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    public static <V extends FileAttributeView> V getFileAttributeView(Path path, Class<V> cls, LinkOption... linkOptionArr) {
        return (V) c(path).h(path, cls, linkOptionArr);
    }

    public static Set<PosixFilePermission> getPosixFilePermissions(Path path, LinkOption... linkOptionArr) {
        return ((PosixFileAttributes) readAttributes(path, PosixFileAttributes.class, linkOptionArr)).permissions();
    }

    public static boolean isDirectory(Path path, LinkOption... linkOptionArr) {
        if (linkOptionArr.length == 0) {
            c(path);
        }
        try {
            return readAttributes(path, BasicFileAttributes.class, linkOptionArr).isDirectory();
        } catch (IOException unused) {
            return false;
        }
    }

    public static boolean isSymbolicLink(Path path) {
        try {
            return readAttributes(path, BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS).isSymbolicLink();
        } catch (IOException unused) {
            return false;
        }
    }

    public static DirectoryStream<Path> newDirectoryStream(Path path) {
        return c(path).r(path, u.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
        if (r3 != r0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0057, code lost:
        r2 = java.util.Arrays.copyOf(r2, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005b, code lost:
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005e, code lost:
        r8.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0061, code lost:
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] readAllBytes(Path path) {
        int read;
        int i = 0;
        SeekableByteChannel b = b(path, new x[0]);
        try {
            InputStream newInputStream = Channels.newInputStream(b);
            long size = b.size();
            if (size <= 2147483639) {
                int i2 = (int) size;
                byte[] bArr = new byte[i2];
                while (true) {
                    int read2 = newInputStream.read(bArr, i, i2 - i);
                    if (read2 > 0) {
                        i += read2;
                    } else if (read2 < 0 || (read = newInputStream.read()) < 0) {
                        break;
                    } else {
                        if (i2 <= 2147483639 - i2) {
                            i2 = Math.max(i2 << 1, 8192);
                        } else if (i2 != 2147483639) {
                            i2 = 2147483639;
                        } else {
                            throw new OutOfMemoryError("Required array size too large");
                        }
                        bArr = Arrays.copyOf(bArr, i2);
                        bArr[i] = (byte) read;
                        i++;
                    }
                }
            } else {
                throw new OutOfMemoryError("Required array size too large");
            }
        } catch (Throwable th) {
            if (b != null) {
                try {
                    b.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static <A extends BasicFileAttributes> A readAttributes(Path path, Class<A> cls, LinkOption... linkOptionArr) {
        return (A) c(path).x(path, cls, linkOptionArr);
    }

    public static Path setPosixFilePermissions(Path path, Set<PosixFilePermission> set) {
        j$.nio.file.attribute.z zVar = (j$.nio.file.attribute.z) getFileAttributeView(path, j$.nio.file.attribute.z.class, new LinkOption[0]);
        if (zVar != null) {
            zVar.a.setPermissions(AbstractC0022m.h(set));
            return path;
        }
        throw new UnsupportedOperationException();
    }

    public static long size(Path path) {
        return readAttributes(path, BasicFileAttributes.class, new LinkOption[0]).size();
    }

    public static Path walkFileTree(Path path, FileVisitor<? super Path> fileVisitor) {
        FileVisitResult visitFile;
        r rVar = new r(EnumSet.noneOf(EnumC0027s.class));
        try {
            C0025p A = rVar.A(path);
            do {
                int i = t.a[A.d().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            visitFile = fileVisitor.postVisitDirectory(A.b(), A.c());
                            if (visitFile == FileVisitResult.SKIP_SIBLINGS) {
                                visitFile = FileVisitResult.CONTINUE;
                            }
                        } else {
                            throw new AssertionError("Should not get here");
                        }
                    } else {
                        visitFile = fileVisitor.preVisitDirectory(A.b(), A.a());
                        if (visitFile == FileVisitResult.SKIP_SUBTREE || visitFile == FileVisitResult.SKIP_SIBLINGS) {
                            rVar.t();
                        }
                    }
                } else {
                    IOException c = A.c();
                    visitFile = c == null ? fileVisitor.visitFile(A.b(), A.a()) : fileVisitor.visitFileFailed(A.b(), c);
                }
                if (Objects.requireNonNull(visitFile) != FileVisitResult.CONTINUE) {
                    if (visitFile == FileVisitResult.TERMINATE) {
                        break;
                    } else if (visitFile == FileVisitResult.SKIP_SIBLINGS) {
                        rVar.u();
                    }
                }
                A = rVar.p();
            } while (A != null);
            rVar.close();
            return path;
        } catch (Throwable th) {
            try {
                rVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
