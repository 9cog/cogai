package defpackage;

import android.os.SystemClock;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: hdo  reason: default package */
/* loaded from: classes.dex */
public final class hdo implements brd {
    private final String A;
    private final Executor B;
    private long C;
    private long D;
    private long E;
    private int F;
    private long G;
    private final hmg H;
    public final eil c = hdc.g();
    public final eil d = hdc.g();
    public final eil e = hdc.g();
    public final eil f = hdc.g();
    public final eil g = new eim(z, TimeUnit.MILLISECONDS);
    public long h;
    public long i;
    public long j;
    public long k;
    public long l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public int w;
    public int x;
    public final nzn y;
    public static final hdo a = new hdo(null, "", null, null);
    private static final hdn z = new hdn();
    public static final lph b = fmi.a;

    public hdo(hmg hmgVar, String str, nzn nznVar, Executor executor) {
        this.H = hmgVar;
        this.A = str;
        this.y = nznVar;
        this.B = executor;
    }

    public static void f() {
        z.a = SystemClock.currentThreadTimeMillis();
    }

    @Override // defpackage.brd
    public final void a() {
        this.F++;
    }

    public final void b(hdo hdoVar) {
        this.h = Math.max(this.h, hdoVar.h);
        this.i = Math.max(this.i, hdoVar.i);
        this.j += hdoVar.j;
        this.k += hdoVar.k;
        this.C += hdoVar.C;
        this.E += hdoVar.E;
        this.m += hdoVar.m;
        this.n += hdoVar.n;
        this.o += hdoVar.o;
        this.F += hdoVar.F;
        this.p += hdoVar.p;
        this.q += hdoVar.q;
        this.r += hdoVar.r;
        this.s += hdoVar.s;
        this.t += hdoVar.t;
        this.u += hdoVar.u;
        this.v += hdoVar.v;
        this.w += hdoVar.w;
        this.x += hdoVar.x;
        this.G += hdoVar.G;
        this.d.c(hdoVar.d.a(TimeUnit.MILLISECONDS), TimeUnit.MILLISECONDS);
        this.e.c(hdoVar.e.a(TimeUnit.MILLISECONDS), TimeUnit.MILLISECONDS);
        this.f.c(hdoVar.f.a(TimeUnit.MILLISECONDS), TimeUnit.MILLISECONDS);
    }

    public final void c() {
        Integer num;
        nzn nznVar = this.y;
        if (nznVar != null && this.B != null) {
            drc drcVar = (drc) nznVar.K(drc.class);
            hmg hmgVar = this.H;
            if (hmgVar != null && (num = (Integer) hmgVar.c()) != null) {
                num.intValue();
            }
            TimeUnit.MILLISECONDS.convert(this.C, TimeUnit.MICROSECONDS);
            TimeUnit.MILLISECONDS.convert(this.D, TimeUnit.MICROSECONDS);
            TimeUnit.MILLISECONDS.convert(this.l, TimeUnit.MICROSECONDS);
            TimeUnit.MILLISECONDS.convert(this.G, TimeUnit.MICROSECONDS);
            TimeUnit.MILLISECONDS.convert(this.E, TimeUnit.MICROSECONDS);
            if (this.A != null) {
                mgb.Q(drcVar.b(), new hdm(this), this.B);
            } else {
                throw new NullPointerException("Null sourcePackageName");
            }
        }
        this.h = 0L;
        this.i = 0L;
        this.j = 0L;
        this.k = 0L;
        this.C = 0L;
        this.D = 0L;
        this.l = 0L;
        this.E = 0L;
        this.m = 0;
        this.n = 0;
        this.o = 0;
        this.F = 0;
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.u = 0;
        this.v = 0;
        this.w = 0;
        this.x = 0;
        this.G = 0L;
        this.d.f();
        this.d.d();
        this.c.f();
        this.c.d();
        this.e.f();
        this.e.d();
        this.f.f();
        this.f.d();
        this.g.f();
        this.g.d();
    }

    public final void d() {
        this.g.e();
        this.c.e();
    }

    public final void e() {
        this.l += this.c.b(TimeUnit.MICROSECONDS);
        this.E += this.d.b(TimeUnit.MICROSECONDS);
        long j = this.D;
        TimeUnit timeUnit = TimeUnit.MICROSECONDS;
        eim eimVar = (eim) this.g;
        if (eimVar.b) {
            eimVar.f();
        }
        this.D = j + timeUnit.convert(eimVar.c, eimVar.a);
        this.C += this.e.b(TimeUnit.MICROSECONDS);
        this.G += this.f.b(TimeUnit.MICROSECONDS);
        this.c.d();
        this.d.d();
        this.g.d();
        this.e.d();
        this.f.d();
    }
}
