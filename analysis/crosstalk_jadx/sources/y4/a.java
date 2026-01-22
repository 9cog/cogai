package y4;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class a<T> extends c<T> {

    /* renamed from: e  reason: collision with root package name */
    static final a<Object> f16497e = new a<>();

    private a() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> c<T> f() {
        return f16497e;
    }

    @Override // y4.c
    public T d(T t9) {
        return (T) d.h(t9, "use Optional.orNull() instead of Optional.or(null)");
    }

    @Override // y4.c
    public T e() {
        return null;
    }

    public boolean equals(Object obj) {
        return obj == this;
    }

    public int hashCode() {
        return 2040732332;
    }

    public String toString() {
        return "Optional.absent()";
    }
}
