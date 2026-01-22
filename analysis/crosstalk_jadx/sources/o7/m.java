package o7;

import java.io.Serializable;
/* loaded from: classes.dex */
final class m<T> implements e<T>, Serializable {

    /* renamed from: e  reason: collision with root package name */
    private y7.a<? extends T> f12372e;

    /* renamed from: f  reason: collision with root package name */
    private volatile Object f12373f;

    /* renamed from: g  reason: collision with root package name */
    private final Object f12374g;

    public m(y7.a<? extends T> initializer, Object obj) {
        kotlin.jvm.internal.k.e(initializer, "initializer");
        this.f12372e = initializer;
        this.f12373f = p.f12378a;
        this.f12374g = obj == null ? this : obj;
    }

    public /* synthetic */ m(y7.a aVar, Object obj, int i10, kotlin.jvm.internal.g gVar) {
        this(aVar, (i10 & 2) != 0 ? null : obj);
    }

    public boolean a() {
        return this.f12373f != p.f12378a;
    }

    @Override // o7.e
    public T getValue() {
        T t9;
        T t10 = (T) this.f12373f;
        p pVar = p.f12378a;
        if (t10 != pVar) {
            return t10;
        }
        synchronized (this.f12374g) {
            t9 = (T) this.f12373f;
            if (t9 == pVar) {
                y7.a<? extends T> aVar = this.f12372e;
                kotlin.jvm.internal.k.b(aVar);
                t9 = aVar.invoke();
                this.f12373f = t9;
                this.f12372e = null;
            }
        }
        return t9;
    }

    public String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
