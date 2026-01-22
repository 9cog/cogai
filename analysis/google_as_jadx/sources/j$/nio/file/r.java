package j$.nio.file;

import j$.nio.file.attribute.BasicFileAttributes;
import java.io.Closeable;
import java.io.IOException;
import java.nio.file.DirectoryIteratorException;
import java.nio.file.FileSystemLoopException;
import java.util.ArrayDeque;
import java.util.EnumSet;
import java.util.Iterator;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class r implements Closeable {
    private final boolean a;
    private final LinkOption[] b;
    private final int c;
    private final ArrayDeque d = new ArrayDeque();
    private boolean e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r(EnumSet enumSet) {
        Iterator it = enumSet.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (AbstractC0023n.a[((EnumC0027s) it.next()).ordinal()] == 1) {
                z = true;
            } else {
                throw new AssertionError("Should not get here");
            }
        }
        this.a = z;
        this.b = z ? new LinkOption[0] : new LinkOption[]{LinkOption.NOFOLLOW_LINKS};
        this.c = Integer.MAX_VALUE;
    }

    private BasicFileAttributes j(Path path) {
        try {
            return Files.readAttributes(path, BasicFileAttributes.class, this.b);
        } catch (IOException e) {
            if (this.a) {
                return Files.readAttributes(path, BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
            }
            throw e;
        }
    }

    private C0025p x(Path path, boolean z) {
        try {
            BasicFileAttributes j = j(path);
            ArrayDeque arrayDeque = this.d;
            if (arrayDeque.size() < this.c && j.isDirectory()) {
                if (this.a) {
                    Object fileKey = j.fileKey();
                    Iterator it = arrayDeque.iterator();
                    while (it.hasNext()) {
                        C0024o c0024o = (C0024o) it.next();
                        Object c = c0024o.c();
                        if (fileKey != null && c != null) {
                            if (fileKey.equals(c)) {
                            }
                        } else if (Files.a(path, c0024o.a())) {
                        }
                        return new C0025p(EnumC0026q.ENTRY, path, new FileSystemLoopException(path.toString()));
                    }
                }
                try {
                    arrayDeque.push(new C0024o(path, j.fileKey(), Files.newDirectoryStream(path)));
                    return new C0025p(EnumC0026q.START_DIRECTORY, path, j);
                } catch (IOException e) {
                    return new C0025p(EnumC0026q.ENTRY, path, e);
                } catch (SecurityException e2) {
                    if (z) {
                        return null;
                    }
                    throw e2;
                }
            }
            return new C0025p(EnumC0026q.ENTRY, path, j);
        } catch (IOException e3) {
            return new C0025p(EnumC0026q.ENTRY, path, e3);
        } catch (SecurityException e4) {
            if (z) {
                return null;
            }
            throw e4;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final C0025p A(Path path) {
        if (!this.e) {
            return x(path, false);
        }
        throw new IllegalStateException("Closed");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (!this.e) {
            while (!this.d.isEmpty()) {
                t();
            }
            this.e = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final C0025p p() {
        Path path;
        IOException iOException;
        C0025p x;
        ArrayDeque arrayDeque = this.d;
        C0024o c0024o = (C0024o) arrayDeque.peek();
        if (c0024o == null) {
            return null;
        }
        do {
            if (!c0024o.e()) {
                Iterator b = c0024o.b();
                try {
                    if (b.hasNext()) {
                        path = (Path) b.next();
                    } else {
                        path = null;
                    }
                    iOException = null;
                } catch (DirectoryIteratorException e) {
                    iOException = e.getCause();
                    path = null;
                }
            } else {
                path = null;
                iOException = null;
            }
            if (path == null) {
                try {
                    c0024o.f().close();
                } catch (IOException e2) {
                    if (iOException == null) {
                        iOException = e2;
                    } else {
                        iOException.addSuppressed(e2);
                    }
                }
                arrayDeque.pop();
                return new C0025p(EnumC0026q.END_DIRECTORY, c0024o.a(), iOException);
            }
            x = x(path, true);
        } while (x == null);
        return x;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void t() {
        ArrayDeque arrayDeque = this.d;
        if (!arrayDeque.isEmpty()) {
            try {
                ((C0024o) arrayDeque.pop()).f().close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void u() {
        ArrayDeque arrayDeque = this.d;
        if (!arrayDeque.isEmpty()) {
            ((C0024o) arrayDeque.peek()).d();
        }
    }
}
