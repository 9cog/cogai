package defpackage;

import j$.nio.file.Files;
import j$.nio.file.LinkOption;
import j$.nio.file.Path;
import j$.nio.file.StandardOpenOption;
import j$.nio.file.attribute.BasicFileAttributes;
import j$.nio.file.attribute.DosFileAttributeView;
import j$.nio.file.attribute.PosixFileAttributes;
import j$.nio.file.attribute.PosixFilePermission;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.io.IOException;
import java.nio.file.NoSuchFileException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: pab  reason: default package */
/* loaded from: classes.dex */
public final class pab {
    public static final LinkOption[] a;
    @Deprecated
    public static final LinkOption[] b;

    static {
        StandardOpenOption standardOpenOption = StandardOpenOption.CREATE;
        a = new LinkOption[0];
        b = new LinkOption[]{LinkOption.NOFOLLOW_LINKS};
    }

    public static BasicFileAttributes a(Path path, Class cls, LinkOption... linkOptionArr) {
        if (path != null) {
            try {
            } catch (IOException | UnsupportedOperationException unused) {
                return null;
            }
        }
        return Files.readAttributes(path, cls, linkOptionArr);
    }

    public static PosixFileAttributes b(Path path, LinkOption... linkOptionArr) {
        return (PosixFileAttributes) a(path, PosixFileAttributes.class, linkOptionArr);
    }

    public static ozu c(Path path, LinkOption[] linkOptionArr, paf... pafVarArr) {
        long j;
        Path e;
        PosixFileAttributes posixFileAttributes;
        if (!Files.isDirectory(path, linkOptionArr)) {
            ozu ozuVar = new ozu();
            long j2 = 0;
            if (f(path, linkOptionArr) && !Files.isSymbolicLink(path)) {
                j = Files.size(path);
            } else {
                j = 0;
            }
            try {
                if (Files.deleteIfExists(path)) {
                    ozuVar.c.b();
                    ozuVar.a.a(j);
                    return ozuVar;
                }
                if (Stream.CC.of(pafVarArr).anyMatch(new Predicate() { // from class: paa
                    public final /* synthetic */ Predicate and(Predicate predicate) {
                        return Predicate$CC.$default$and(this, predicate);
                    }

                    public final /* synthetic */ Predicate negate() {
                        return Predicate$CC.$default$negate(this);
                    }

                    public final /* synthetic */ Predicate or(Predicate predicate) {
                        return Predicate$CC.$default$or(this, predicate);
                    }

                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        paf pafVar = (paf) obj;
                        LinkOption[] linkOptionArr2 = pab.a;
                        if (pafVar == paf.a) {
                            return true;
                        }
                        return false;
                    }
                })) {
                    posixFileAttributes = b(e, linkOptionArr);
                    d(path, linkOptionArr);
                }
                if (f(path, linkOptionArr) && !Files.isSymbolicLink(path)) {
                    j2 = Files.size(path);
                }
                if (Files.deleteIfExists(path)) {
                    ozuVar.c.b();
                    ozuVar.a.a(j2);
                }
                if (posixFileAttributes != null) {
                    Files.setPosixFilePermissions(e, posixFileAttributes.permissions());
                }
                return ozuVar;
            } catch (Throwable th) {
                if (posixFileAttributes != null) {
                    Files.setPosixFilePermissions(e, posixFileAttributes.permissions());
                }
                throw th;
            }
            e = e(path);
            posixFileAttributes = null;
        } else {
            throw new NoSuchFileException(path.toString());
        }
    }

    public static void d(Path path, LinkOption... linkOptionArr) {
        try {
            DosFileAttributeView dosFileAttributeView = (DosFileAttributeView) Files.getFileAttributeView(path, DosFileAttributeView.class, linkOptionArr);
            if (dosFileAttributeView != null) {
                dosFileAttributeView.setReadOnly(false);
                return;
            }
        } catch (IOException unused) {
        }
        Path e = e(path);
        if (f(e, linkOptionArr) && b(e, linkOptionArr) != null) {
            List asList = Arrays.asList(PosixFilePermission.OWNER_WRITE, PosixFilePermission.OWNER_EXECUTE);
            if (e != null) {
                Set<PosixFilePermission> posixFilePermissions = Files.getPosixFilePermissions(e, linkOptionArr);
                HashSet hashSet = new HashSet(posixFilePermissions);
                hashSet.addAll(asList);
                if (!hashSet.equals(posixFilePermissions)) {
                    Files.setPosixFilePermissions(e, hashSet);
                    return;
                }
                return;
            }
            return;
        }
        throw new IOException(String.format("DOS or POSIX file operations not available for '%s', linkOptions %s", path, Arrays.toString(linkOptionArr)));
    }

    private static Path e(Path path) {
        if (path == null) {
            return null;
        }
        return path.getParent();
    }

    private static boolean f(Path path, LinkOption... linkOptionArr) {
        if (path != null) {
            if (linkOptionArr != null) {
                if (Files.exists(path, linkOptionArr)) {
                    return true;
                }
            } else if (Files.exists(path, new LinkOption[0])) {
                return true;
            }
        }
        return false;
    }
}
