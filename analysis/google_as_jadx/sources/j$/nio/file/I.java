package j$.nio.file;
/* loaded from: classes2.dex */
public final /* synthetic */ class I implements PathMatcher {
    public final /* synthetic */ java.nio.file.PathMatcher a;

    private /* synthetic */ I(java.nio.file.PathMatcher pathMatcher) {
        this.a = pathMatcher;
    }

    public static /* synthetic */ PathMatcher a(java.nio.file.PathMatcher pathMatcher) {
        if (pathMatcher == null) {
            return null;
        }
        return pathMatcher instanceof J ? ((J) pathMatcher).a : new I(pathMatcher);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        java.nio.file.PathMatcher pathMatcher = this.a;
        if (obj instanceof I) {
            obj = ((I) obj).a;
        }
        return pathMatcher.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.a.hashCode();
    }

    @Override // j$.nio.file.PathMatcher
    public final /* synthetic */ boolean matches(Path path) {
        boolean matches;
        matches = this.a.matches(C.o(path));
        return matches;
    }
}
