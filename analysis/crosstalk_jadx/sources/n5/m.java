package n5;

import k5.p;
import k5.q;
import k5.w;
import k5.x;
/* loaded from: classes.dex */
public final class m<T> extends l<T> {

    /* renamed from: a  reason: collision with root package name */
    private final q<T> f11956a;

    /* renamed from: b  reason: collision with root package name */
    private final k5.i<T> f11957b;

    /* renamed from: c  reason: collision with root package name */
    final k5.e f11958c;

    /* renamed from: d  reason: collision with root package name */
    private final r5.a<T> f11959d;

    /* renamed from: e  reason: collision with root package name */
    private final x f11960e;

    /* renamed from: f  reason: collision with root package name */
    private final m<T>.b f11961f = new b();

    /* renamed from: g  reason: collision with root package name */
    private final boolean f11962g;

    /* renamed from: h  reason: collision with root package name */
    private volatile w<T> f11963h;

    /* loaded from: classes.dex */
    private final class b implements p, k5.h {
        private b() {
        }
    }

    public m(q<T> qVar, k5.i<T> iVar, k5.e eVar, r5.a<T> aVar, x xVar, boolean z9) {
        this.f11956a = qVar;
        this.f11957b = iVar;
        this.f11958c = eVar;
        this.f11959d = aVar;
        this.f11960e = xVar;
        this.f11962g = z9;
    }

    private w<T> f() {
        w<T> wVar = this.f11963h;
        if (wVar != null) {
            return wVar;
        }
        w<T> m10 = this.f11958c.m(this.f11960e, this.f11959d);
        this.f11963h = m10;
        return m10;
    }

    @Override // k5.w
    public T b(s5.a aVar) {
        if (this.f11957b == null) {
            return f().b(aVar);
        }
        k5.j a10 = m5.m.a(aVar);
        if (this.f11962g && a10.u()) {
            return null;
        }
        return this.f11957b.a(a10, this.f11959d.d(), this.f11961f);
    }

    @Override // k5.w
    public void d(s5.c cVar, T t9) {
        q<T> qVar = this.f11956a;
        if (qVar == null) {
            f().d(cVar, t9);
        } else if (this.f11962g && t9 == null) {
            cVar.y();
        } else {
            m5.m.b(qVar.a(t9, this.f11959d.d(), this.f11961f), cVar);
        }
    }

    @Override // n5.l
    public w<T> e() {
        return this.f11956a != null ? this : f();
    }
}
