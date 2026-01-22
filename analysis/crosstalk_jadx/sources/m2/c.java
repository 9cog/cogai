package m2;
/* loaded from: classes.dex */
public final class c<T> implements b<T> {

    /* renamed from: b  reason: collision with root package name */
    private static final c<Object> f11675b = new c<>(null);

    /* renamed from: a  reason: collision with root package name */
    private final T f11676a;

    private c(T t9) {
        this.f11676a = t9;
    }

    public static <T> b<T> a(T t9) {
        return new c(d.c(t9, "instance cannot be null"));
    }

    @Override // n7.a
    public T get() {
        return this.f11676a;
    }
}
