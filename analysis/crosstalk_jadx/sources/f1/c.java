package f1;
/* loaded from: classes.dex */
final class c<T> extends n<T> {

    /* renamed from: a  reason: collision with root package name */
    private final T f8603a;

    /* renamed from: b  reason: collision with root package name */
    private final int f8604b;

    public c(T t9, int i10) {
        super(null);
        this.f8603a = t9;
        this.f8604b = i10;
    }

    public final void a() {
        T t9 = this.f8603a;
        if (!((t9 != null ? t9.hashCode() : 0) == this.f8604b)) {
            throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.".toString());
        }
    }

    public final T b() {
        return this.f8603a;
    }
}
