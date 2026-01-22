package j$.desugar.sun.nio.fs;

import j$.nio.file.AbstractC0019j;
import j$.nio.file.EnumC0002a;
import j$.nio.file.LinkOption;
import j$.nio.file.O;
import j$.nio.file.P;
import j$.nio.file.Path;
import j$.nio.file.Q;
import j$.nio.file.S;
import j$.util.DesugarArrays;
import j$.util.Objects;
import j$.util.stream.Collectors;
import java.io.File;
import java.net.URI;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
/* loaded from: classes2.dex */
public final class o implements Path {
    private static final Pattern h = Pattern.compile("/+");
    private final AbstractC0019j a;
    private final String b;
    private final List c;
    private final boolean d;
    private final String e;
    private final String f;
    private volatile byte[] g;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public o(AbstractC0019j abstractC0019j, String str, String str2, String str3) {
        this(abstractC0019j, r3, r9, str2, str3);
        List list;
        boolean startsWith = str.startsWith("/");
        if (str.isEmpty()) {
            list = Collections.singletonList("");
        } else {
            list = (List) DesugarArrays.stream(h.split(str)).filter(new n(0)).collect(Collectors.b());
        }
    }

    @Override // j$.nio.file.Path
    /* renamed from: A */
    public final o L(Path path) {
        if (Objects.requireNonNull(path) instanceof o) {
            o parent = getParent();
            if (parent == null) {
                return (o) path;
            }
            return parent.t(path);
        }
        throw new IllegalArgumentException(String.format("Expected to resolve paths on the same file system as DesugarUnixPath, but gets %s (%s).", path, path.getFileSystem()));
    }

    @Override // j$.nio.file.Path
    public final boolean C(Path path) {
        int size;
        Objects.requireNonNull(path);
        if (!(path instanceof o)) {
            return false;
        }
        o oVar = (o) path;
        if (this.d != oVar.d || this.c.size() < (size = oVar.c.size())) {
            return false;
        }
        for (int i = 0; i < size; i++) {
            if (!getName(i).equals(oVar.getName(i))) {
                return false;
            }
        }
        return true;
    }

    @Override // j$.nio.file.Path
    /* renamed from: G */
    public final o toAbsolutePath() {
        if (this.d) {
            return this;
        }
        String str = this.f;
        AbstractC0019j abstractC0019j = this.a;
        String str2 = this.e;
        return new o(abstractC0019j, str2, str2, str).t(this);
    }

    @Override // j$.nio.file.Path
    public final boolean H(Path path) {
        Objects.requireNonNull(path);
        if (!(path instanceof o)) {
            return false;
        }
        o oVar = (o) path;
        if (oVar.d) {
            return equals(path);
        }
        int size = oVar.c.size();
        List list = this.c;
        if (list.size() < size) {
            return false;
        }
        int size2 = list.size();
        for (int i = size - 1; i >= 0; i--) {
            if (!getName((i - size) + size2).equals(oVar.getName(i))) {
                return false;
            }
        }
        return true;
    }

    @Override // j$.nio.file.Path
    public final Q M(S s, O... oArr) {
        p(s, oArr, new P[0]);
        throw null;
    }

    @Override // j$.nio.file.Path
    public final Path b0(Path path) {
        int i = 0;
        if (path instanceof o) {
            if (this.d == ((o) path).d) {
                List list = ((o) path).c;
                List list2 = this.c;
                int size = list2.size();
                int size2 = list.size();
                while (i < size && i < size2 && ((String) list2.get(i)).equals(list.get(i))) {
                    i++;
                }
                ArrayList arrayList = new ArrayList();
                for (int i2 = i; i2 < size; i2++) {
                    arrayList.add("..");
                }
                while (i < size2) {
                    arrayList.add((String) list.get(i));
                    i++;
                }
                return new o(this.a, false, arrayList, this.e, this.f);
            }
            throw new IllegalArgumentException("'other' is different type of Path in absolute property.");
        }
        throw new IllegalArgumentException(String.format("Expected to resolve paths on the same file system as DesugarUnixPath, but gets %s (%s).", path, path.getFileSystem()));
    }

    @Override // j$.nio.file.Path
    public final boolean endsWith(String str) {
        return H(new o(this.a, str, this.e, this.f));
    }

    @Override // j$.nio.file.Path
    public final boolean equals(Object obj) {
        if (!(obj instanceof o) || compareTo((o) obj) != 0) {
            return false;
        }
        return true;
    }

    @Override // j$.nio.file.Path
    public final Path getFileName() {
        List list = this.c;
        if (list.isEmpty()) {
            if (this.d) {
                return null;
            }
            return this;
        }
        String str = this.f;
        return new o(this.a, (String) list.get(list.size() - 1), this.e, str);
    }

    @Override // j$.nio.file.Path
    public final AbstractC0019j getFileSystem() {
        return this.a;
    }

    @Override // j$.nio.file.Path
    public final int getNameCount() {
        return this.c.size();
    }

    @Override // j$.nio.file.Path
    public final Path getRoot() {
        if (this.d) {
            String str = this.e;
            AbstractC0019j abstractC0019j = this.a;
            String str2 = this.f;
            return new o(abstractC0019j, str2, str, str2);
        }
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // j$.nio.file.Path
    public final boolean isAbsolute() {
        return this.d;
    }

    @Override // j$.nio.file.Path, java.lang.Iterable
    public final Iterator iterator() {
        return Path.CC.a(this);
    }

    @Override // j$.nio.file.Path
    public final Path normalize() {
        String str;
        ArrayDeque arrayDeque = new ArrayDeque();
        for (String str2 : this.c) {
            str2.getClass();
            if (!str2.equals(".")) {
                if (!str2.equals("..")) {
                    arrayDeque.add(str2);
                } else {
                    arrayDeque.removeLast();
                }
            }
        }
        if (this.d) {
            str = "/";
        } else {
            str = "";
        }
        String a = g.a(arrayDeque);
        return new o(this.a, str + a, this.e, this.f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final byte[] o() {
        if (this.g == null) {
            this.g = this.b.getBytes(q.a());
        }
        return this.g;
    }

    @Override // j$.nio.file.Path
    public final Q p(S s, O[] oArr, P... pArr) {
        throw new UnsupportedOperationException("Watch Service is not supported");
    }

    @Override // j$.nio.file.Path
    /* renamed from: r */
    public final o getName(int i) {
        if (i >= 0) {
            List list = this.c;
            if (i < list.size()) {
                return new o(this.a, (String) list.get(i), this.e, this.f);
            }
        }
        throw new IllegalArgumentException(String.format("Requested name for index (%d) is out of bound in \n%s.", Integer.valueOf(i), this));
    }

    @Override // j$.nio.file.Path
    public final Path resolve(String str) {
        return t(getFileSystem().p(str, new String[0]));
    }

    @Override // j$.nio.file.Path
    public final Path resolveSibling(String str) {
        return L(new o(this.a, str, this.e, this.f));
    }

    @Override // j$.nio.file.Path
    public final boolean startsWith(String str) {
        return C(new o(this.a, str, this.e, this.f));
    }

    @Override // j$.nio.file.Path
    public final Path subpath(int i, int i2) {
        return new o(this.a, g.a(this.c.subList(i, i2)), this.e, this.f);
    }

    @Override // j$.nio.file.Path
    public final File toFile() {
        return new File(this.b);
    }

    @Override // j$.nio.file.Path
    public final String toString() {
        return this.b;
    }

    @Override // j$.nio.file.Path
    public final URI toUri() {
        return p.f(this);
    }

    @Override // j$.nio.file.Path
    public final Path u(LinkOption[] linkOptionArr) {
        AbstractC0019j abstractC0019j = this.a;
        abstractC0019j.D().a(this, EnumC0002a.READ);
        if (Arrays.asList(linkOptionArr).contains(LinkOption.NOFOLLOW_LINKS)) {
            return toAbsolutePath();
        }
        return new o(abstractC0019j, toFile().getCanonicalPath(), this.e, this.f);
    }

    @Override // j$.nio.file.Path
    /* renamed from: v */
    public final o getParent() {
        List list = this.c;
        int size = list.size();
        if (size != 0) {
            boolean z = this.d;
            if (size != 1 || z) {
                StringBuilder sb = new StringBuilder();
                if (z) {
                    sb.append("/");
                }
                sb.append(g.a(list.subList(0, size - 1)));
                return new o(this.a, sb.toString(), this.e, this.f);
            }
            return null;
        }
        return null;
    }

    @Override // j$.nio.file.Path
    /* renamed from: w */
    public final o t(Path path) {
        if (path instanceof o) {
            if (((o) path).d) {
                return (o) path;
            }
            String valueOf = String.valueOf(path);
            return new o(this.a, this.b + "/" + valueOf, this.e, this.f);
        }
        throw new IllegalArgumentException(String.format("Expected to resolve paths on the same file system as DesugarUnixPath, but gets %s (%s).", path, path.getFileSystem()));
    }

    @Override // java.lang.Comparable
    /* renamed from: x */
    public final int compareTo(Path path) {
        return this.b.compareTo(((o) path).b);
    }

    private o(AbstractC0019j abstractC0019j, boolean z, List list, String str, String str2) {
        this.a = abstractC0019j;
        this.d = z;
        this.c = list;
        String str3 = z ? "/" : "";
        String a = g.a(list);
        this.b = str3 + a;
        this.e = str;
        this.f = str2;
    }
}
