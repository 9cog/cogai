package p8;
/* loaded from: classes.dex */
public final class c extends f {

    /* renamed from: m  reason: collision with root package name */
    public static final c f12676m = new c();

    private c() {
        super(l.f12689c, l.f12690d, l.f12691e, l.f12687a);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // i8.g0
    public String toString() {
        return "Dispatchers.Default";
    }
}
