package defpackage;

import j$.nio.file.FileVisitResult;
import j$.nio.file.Files;
import j$.nio.file.LinkOption;
import j$.nio.file.Path;
import j$.nio.file.attribute.BasicFileAttributes;
import j$.util.Objects;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.NoSuchFileException;
import java.util.Arrays;
import java.util.function.Function;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: ozx  reason: default package */
/* loaded from: classes.dex */
public final class ozx extends ozw {
    private final String[] b;
    private final boolean c;
    private final LinkOption[] d;

    public ozx(ozu ozuVar, LinkOption[] linkOptionArr, paf[] pafVarArr, String... strArr) {
        super(ozuVar);
        LinkOption[] linkOptionArr2;
        String[] strArr2 = (String[]) strArr.clone();
        Arrays.sort(strArr2);
        this.b = strArr2;
        int i = ozs.a;
        this.c = Stream.CC.of(pafVarArr).anyMatch(new Predicate() { // from class: pae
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
                if (paf.a == ((paf) obj)) {
                    return true;
                }
                return false;
            }
        });
        if (linkOptionArr == null) {
            linkOptionArr2 = (LinkOption[]) pab.b.clone();
        } else {
            linkOptionArr2 = (LinkOption[]) linkOptionArr.clone();
        }
        this.d = linkOptionArr2;
    }

    private final boolean e(Path path) {
        Path path2;
        LinkOption[] linkOptionArr = pab.a;
        Function function = new Function() { // from class: ozz
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function2) {
                return Function$CC.$default$andThen(this, function2);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((Path) obj).toString();
            }

            public final /* synthetic */ Function compose(Function function2) {
                return Function$CC.$default$compose(this, function2);
            }
        };
        Object obj = null;
        if (path != null) {
            path2 = path.getFileName();
        } else {
            path2 = null;
        }
        if (path2 != null) {
            obj = function.apply(path2);
        }
        if (Arrays.binarySearch(this.b, (String) obj) < 0) {
            return true;
        }
        return false;
    }

    @Override // defpackage.ozw
    public final FileVisitResult a(Path path, IOException iOException) {
        LinkOption[] linkOptionArr = pab.a;
        DirectoryStream<Path> newDirectoryStream = Files.newDirectoryStream(path);
        try {
            boolean hasNext = newDirectoryStream.iterator().hasNext();
            if (newDirectoryStream != null) {
                newDirectoryStream.close();
            }
            if (!hasNext) {
                Files.deleteIfExists(path);
            }
            return super.postVisitDirectory(path, iOException);
        } catch (Throwable th) {
            if (newDirectoryStream != null) {
                try {
                    newDirectoryStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // defpackage.ozw
    public final FileVisitResult b(Path path, BasicFileAttributes basicFileAttributes) {
        super.preVisitDirectory(path, basicFileAttributes);
        if (e(path)) {
            return FileVisitResult.CONTINUE;
        }
        return FileVisitResult.SKIP_SUBTREE;
    }

    @Override // defpackage.ozw
    public final FileVisitResult c(Path path, BasicFileAttributes basicFileAttributes) {
        if (e(path)) {
            if (Files.exists(path, this.d)) {
                if (this.c) {
                    pab.d(path, this.d);
                }
                Files.deleteIfExists(path);
            }
            if (Files.isSymbolicLink(path)) {
                try {
                    Files.delete(path);
                } catch (NoSuchFileException unused) {
                }
            }
        }
        d(basicFileAttributes);
        return FileVisitResult.CONTINUE;
    }

    @Override // defpackage.ozw
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj) || getClass() != obj.getClass()) {
            return false;
        }
        ozx ozxVar = (ozx) obj;
        if (this.c == ozxVar.c && Arrays.equals(this.b, ozxVar.b)) {
            return true;
        }
        return false;
    }

    @Override // defpackage.ozw
    public final int hashCode() {
        return (((super.hashCode() * 31) + Arrays.hashCode(this.b)) * 31) + Objects.hash(Boolean.valueOf(this.c));
    }

    @Override // defpackage.ozw, j$.nio.file.SimpleFileVisitor, j$.nio.file.FileVisitor
    public final /* bridge */ /* synthetic */ FileVisitResult postVisitDirectory(Object obj, IOException iOException) {
        return postVisitDirectory((Path) obj, iOException);
    }

    @Override // defpackage.ozw, j$.nio.file.SimpleFileVisitor, j$.nio.file.FileVisitor
    public final /* bridge */ /* synthetic */ FileVisitResult preVisitDirectory(Object obj, BasicFileAttributes basicFileAttributes) {
        return preVisitDirectory((Path) obj, basicFileAttributes);
    }

    @Override // defpackage.ozw, j$.nio.file.SimpleFileVisitor, j$.nio.file.FileVisitor
    public final /* bridge */ /* synthetic */ FileVisitResult visitFile(Object obj, BasicFileAttributes basicFileAttributes) {
        return visitFile((Path) obj, basicFileAttributes);
    }
}
