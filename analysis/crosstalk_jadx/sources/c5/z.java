package c5;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class z<T> implements j5.b<T> {

    /* renamed from: c  reason: collision with root package name */
    private static final j5.a<Object> f5909c = x.b();

    /* renamed from: d  reason: collision with root package name */
    private static final j5.b<Object> f5910d = y.a();

    /* renamed from: a  reason: collision with root package name */
    private j5.a<T> f5911a;

    /* renamed from: b  reason: collision with root package name */
    private volatile j5.b<T> f5912b;

    private z(j5.a<T> aVar, j5.b<T> bVar) {
        this.f5911a = aVar;
        this.f5912b = bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> z<T> a() {
        return new z<>(f5909c, f5910d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void b(j5.b bVar) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Object c() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(j5.b<T> bVar) {
        j5.a<T> aVar;
        if (this.f5912b != f5910d) {
            throw new IllegalStateException("provide() can be called only once.");
        }
        synchronized (this) {
            aVar = this.f5911a;
            this.f5911a = null;
            this.f5912b = bVar;
        }
        aVar.a(bVar);
    }

    @Override // j5.b
    public T get() {
        return this.f5912b.get();
    }
}
