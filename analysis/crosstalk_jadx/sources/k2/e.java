package k2;

import android.content.Context;
import java.util.concurrent.Executor;
import k2.u;
import r2.w;
import r2.x;
import s2.m0;
import s2.n0;
import s2.u0;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class e extends u {

    /* renamed from: e  reason: collision with root package name */
    private n7.a<Executor> f11138e;

    /* renamed from: f  reason: collision with root package name */
    private n7.a<Context> f11139f;

    /* renamed from: g  reason: collision with root package name */
    private n7.a f11140g;

    /* renamed from: h  reason: collision with root package name */
    private n7.a f11141h;

    /* renamed from: i  reason: collision with root package name */
    private n7.a f11142i;

    /* renamed from: j  reason: collision with root package name */
    private n7.a<String> f11143j;

    /* renamed from: k  reason: collision with root package name */
    private n7.a<m0> f11144k;

    /* renamed from: l  reason: collision with root package name */
    private n7.a<r2.f> f11145l;

    /* renamed from: m  reason: collision with root package name */
    private n7.a<x> f11146m;

    /* renamed from: n  reason: collision with root package name */
    private n7.a<q2.c> f11147n;

    /* renamed from: o  reason: collision with root package name */
    private n7.a<r2.r> f11148o;

    /* renamed from: p  reason: collision with root package name */
    private n7.a<r2.v> f11149p;

    /* renamed from: q  reason: collision with root package name */
    private n7.a<t> f11150q;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b implements u.a {

        /* renamed from: a  reason: collision with root package name */
        private Context f11151a;

        private b() {
        }

        @Override // k2.u.a
        /* renamed from: b */
        public b a(Context context) {
            this.f11151a = (Context) m2.d.b(context);
            return this;
        }

        @Override // k2.u.a
        public u build() {
            m2.d.a(this.f11151a, Context.class);
            return new e(this.f11151a);
        }
    }

    private e(Context context) {
        g(context);
    }

    public static u.a c() {
        return new b();
    }

    private void g(Context context) {
        this.f11138e = m2.a.a(k.a());
        m2.b a10 = m2.c.a(context);
        this.f11139f = a10;
        l2.j a11 = l2.j.a(a10, u2.c.a(), u2.d.a());
        this.f11140g = a11;
        this.f11141h = m2.a.a(l2.l.a(this.f11139f, a11));
        this.f11142i = u0.a(this.f11139f, s2.g.a(), s2.i.a());
        this.f11143j = m2.a.a(s2.h.a(this.f11139f));
        this.f11144k = m2.a.a(n0.a(u2.c.a(), u2.d.a(), s2.j.a(), this.f11142i, this.f11143j));
        q2.g b10 = q2.g.b(u2.c.a());
        this.f11145l = b10;
        q2.i a12 = q2.i.a(this.f11139f, this.f11144k, b10, u2.d.a());
        this.f11146m = a12;
        n7.a<Executor> aVar = this.f11138e;
        n7.a aVar2 = this.f11141h;
        n7.a<m0> aVar3 = this.f11144k;
        this.f11147n = q2.d.a(aVar, aVar2, a12, aVar3, aVar3);
        n7.a<Context> aVar4 = this.f11139f;
        n7.a aVar5 = this.f11141h;
        n7.a<m0> aVar6 = this.f11144k;
        this.f11148o = r2.s.a(aVar4, aVar5, aVar6, this.f11146m, this.f11138e, aVar6, u2.c.a(), u2.d.a(), this.f11144k);
        n7.a<Executor> aVar7 = this.f11138e;
        n7.a<m0> aVar8 = this.f11144k;
        this.f11149p = w.a(aVar7, aVar8, this.f11146m, aVar8);
        this.f11150q = m2.a.a(v.a(u2.c.a(), u2.d.a(), this.f11147n, this.f11148o, this.f11149p));
    }

    @Override // k2.u
    s2.d a() {
        return this.f11144k.get();
    }

    @Override // k2.u
    t b() {
        return this.f11150q.get();
    }
}
