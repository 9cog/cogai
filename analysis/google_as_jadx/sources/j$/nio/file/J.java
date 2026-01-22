package j$.nio.file;
/* loaded from: classes2.dex */
public final /* synthetic */ class J implements java.nio.file.PathMatcher {
    public final /* synthetic */ PathMatcher a;

    private /* synthetic */ J(PathMatcher pathMatcher) {
        this.a = pathMatcher;
    }

    public static /* synthetic */ java.nio.file.PathMatcher a(PathMatcher pathMatcher) {
        if (pathMatcher == null) {
            return null;
        }
        return pathMatcher instanceof I ? ((I) pathMatcher).a : new J(pathMatcher);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        PathMatcher pathMatcher = this.a;
        if (obj instanceof J) {
            obj = ((J) obj).a;
        }
        return pathMatcher.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.a.hashCode();
    }

    @Override // java.nio.file.PathMatcher
    public final /* synthetic */ boolean matches(java.nio.file.Path path) {
        return this.a.matches(B.o(path));
    }
}
