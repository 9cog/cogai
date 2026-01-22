package c5;
/* loaded from: classes.dex */
public class u<T> implements j5.b<T> {

    /* renamed from: c  reason: collision with root package name */
    private static final Object f5902c = new Object();

    /* renamed from: a  reason: collision with root package name */
    private volatile Object f5903a = f5902c;

    /* renamed from: b  reason: collision with root package name */
    private volatile j5.b<T> f5904b;

    public u(j5.b<T> bVar) {
        this.f5904b = bVar;
    }

    @Override // j5.b
    public T get() {
        T t9 = (T) this.f5903a;
        Object obj = f5902c;
        if (t9 == obj) {
            synchronized (this) {
                t9 = this.f5903a;
                if (t9 == obj) {
                    t9 = this.f5904b.get();
                    this.f5903a = t9;
                    this.f5904b = null;
                }
            }
        }
        return t9;
    }
}
