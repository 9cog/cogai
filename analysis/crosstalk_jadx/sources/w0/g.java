package w0;
/* loaded from: classes.dex */
public class g<T> extends f<T> {

    /* renamed from: c  reason: collision with root package name */
    private final Object f15830c;

    public g(int i10) {
        super(i10);
        this.f15830c = new Object();
    }

    @Override // w0.f, w0.e
    public boolean a(T instance) {
        boolean a10;
        kotlin.jvm.internal.k.e(instance, "instance");
        synchronized (this.f15830c) {
            a10 = super.a(instance);
        }
        return a10;
    }

    @Override // w0.f, w0.e
    public T b() {
        T t9;
        synchronized (this.f15830c) {
            t9 = (T) super.b();
        }
        return t9;
    }
}
