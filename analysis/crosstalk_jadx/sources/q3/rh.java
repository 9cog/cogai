package q3;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import com.google.android.gms.dynamite.DynamiteModule;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public final class rh {

    /* renamed from: k  reason: collision with root package name */
    private static k1 f13569k;

    /* renamed from: l  reason: collision with root package name */
    private static final m1 f13570l = m1.c("optional-module-barcode", "com.google.android.gms.vision.barcode");

    /* renamed from: a  reason: collision with root package name */
    private final String f13571a;

    /* renamed from: b  reason: collision with root package name */
    private final String f13572b;

    /* renamed from: c  reason: collision with root package name */
    private final hh f13573c;

    /* renamed from: d  reason: collision with root package name */
    private final x5.n f13574d;

    /* renamed from: e  reason: collision with root package name */
    private final w3.l f13575e;

    /* renamed from: f  reason: collision with root package name */
    private final w3.l f13576f;

    /* renamed from: g  reason: collision with root package name */
    private final String f13577g;

    /* renamed from: h  reason: collision with root package name */
    private final int f13578h;

    /* renamed from: i  reason: collision with root package name */
    private final Map f13579i = new HashMap();

    /* renamed from: j  reason: collision with root package name */
    private final Map f13580j = new HashMap();

    public rh(Context context, final x5.n nVar, hh hhVar, String str) {
        this.f13571a = context.getPackageName();
        this.f13572b = x5.c.a(context);
        this.f13574d = nVar;
        this.f13573c = hhVar;
        ei.a();
        this.f13577g = str;
        this.f13575e = x5.g.a().b(new Callable() { // from class: q3.lh
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return rh.this.b();
            }
        });
        x5.g a10 = x5.g.a();
        nVar.getClass();
        this.f13576f = a10.b(new Callable() { // from class: q3.mh
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return x5.n.this.a();
            }
        });
        m1 m1Var = f13570l;
        this.f13578h = m1Var.containsKey(str) ? DynamiteModule.b(context, (String) m1Var.get(str)) : -1;
    }

    static long a(List list, double d10) {
        return ((Long) list.get(Math.max(((int) Math.ceil((d10 / 100.0d) * list.size())) - 1, 0))).longValue();
    }

    private static synchronized k1 i() {
        synchronized (rh.class) {
            k1 k1Var = f13569k;
            if (k1Var != null) {
                return k1Var;
            }
            androidx.core.os.j a10 = androidx.core.os.f.a(Resources.getSystem().getConfiguration());
            h1 h1Var = new h1();
            for (int i10 = 0; i10 < a10.g(); i10++) {
                h1Var.e(x5.c.b(a10.d(i10)));
            }
            k1 g10 = h1Var.g();
            f13569k = g10;
            return g10;
        }
    }

    private final String j() {
        return this.f13575e.m() ? (String) this.f13575e.j() : b3.o.a().b(this.f13577g);
    }

    private final boolean k(ed edVar, long j10, long j11) {
        return this.f13579i.get(edVar) == null || j10 - ((Long) this.f13579i.get(edVar)).longValue() > TimeUnit.SECONDS.toMillis(30L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ String b() {
        return b3.o.a().b(this.f13577g);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(gh ghVar, ed edVar, String str) {
        ghVar.a(edVar);
        String c10 = ghVar.c();
        cg cgVar = new cg();
        cgVar.b(this.f13571a);
        cgVar.c(this.f13572b);
        cgVar.h(i());
        cgVar.g(Boolean.TRUE);
        cgVar.l(c10);
        cgVar.j(str);
        cgVar.i(this.f13576f.m() ? (String) this.f13576f.j() : this.f13574d.a());
        cgVar.d(10);
        cgVar.k(Integer.valueOf(this.f13578h));
        ghVar.b(cgVar);
        this.f13573c.a(ghVar);
    }

    public final void d(gh ghVar, ed edVar) {
        e(ghVar, edVar, j());
    }

    public final void e(final gh ghVar, final ed edVar, final String str) {
        x5.g.d().execute(new Runnable() { // from class: q3.nh
            @Override // java.lang.Runnable
            public final void run() {
                rh.this.c(ghVar, edVar, str);
            }
        });
    }

    public final void f(qh qhVar, ed edVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (k(edVar, elapsedRealtime, 30L)) {
            this.f13579i.put(edVar, Long.valueOf(elapsedRealtime));
            e(qhVar.zza(), edVar, j());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(ed edVar, com.google.mlkit.vision.barcode.internal.h hVar) {
        p1 p1Var = (p1) this.f13580j.get(edVar);
        if (p1Var != null) {
            for (Object obj : p1Var.c()) {
                ArrayList<Long> arrayList = new ArrayList(p1Var.b(obj));
                Collections.sort(arrayList);
                cc ccVar = new cc();
                long j10 = 0;
                for (Long l10 : arrayList) {
                    j10 += l10.longValue();
                }
                ccVar.a(Long.valueOf(j10 / arrayList.size()));
                ccVar.c(Long.valueOf(a(arrayList, 100.0d)));
                ccVar.f(Long.valueOf(a(arrayList, 75.0d)));
                ccVar.d(Long.valueOf(a(arrayList, 50.0d)));
                ccVar.b(Long.valueOf(a(arrayList, 25.0d)));
                ccVar.e(Long.valueOf(a(arrayList, 0.0d)));
                e(hVar.a(obj, arrayList.size(), ccVar.g()), edVar, j());
            }
            this.f13580j.remove(edVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(final ed edVar, Object obj, long j10, final com.google.mlkit.vision.barcode.internal.h hVar) {
        if (!this.f13580j.containsKey(edVar)) {
            this.f13580j.put(edVar, n0.p());
        }
        ((p1) this.f13580j.get(edVar)).a(obj, Long.valueOf(j10));
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (k(edVar, elapsedRealtime, 30L)) {
            this.f13579i.put(edVar, Long.valueOf(elapsedRealtime));
            x5.g.d().execute(new Runnable() { // from class: q3.ph
                @Override // java.lang.Runnable
                public final void run() {
                    rh.this.g(edVar, hVar);
                }
            });
        }
    }
}
