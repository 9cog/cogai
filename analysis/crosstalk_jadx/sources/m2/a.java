package m2;
/* loaded from: classes.dex */
public final class a<T> implements n7.a<T> {

    /* renamed from: c  reason: collision with root package name */
    private static final Object f11672c = new Object();

    /* renamed from: a  reason: collision with root package name */
    private volatile n7.a<T> f11673a;

    /* renamed from: b  reason: collision with root package name */
    private volatile Object f11674b = f11672c;

    private a(n7.a<T> aVar) {
        this.f11673a = aVar;
    }

    public static <P extends n7.a<T>, T> n7.a<T> a(P p10) {
        d.b(p10);
        return p10 instanceof a ? p10 : new a(p10);
    }

    public static Object b(Object obj, Object obj2) {
        if (!(obj != f11672c) || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // n7.a
    public T get() {
        T t9 = (T) this.f11674b;
        Object obj = f11672c;
        if (t9 == obj) {
            synchronized (this) {
                t9 = this.f11674b;
                if (t9 == obj) {
                    t9 = this.f11673a.get();
                    this.f11674b = b(this.f11674b, t9);
                    this.f11673a = null;
                }
            }
        }
        return t9;
    }
}
