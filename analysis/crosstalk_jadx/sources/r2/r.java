package r2;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import l2.g;
import n2.c;
import t2.b;
/* loaded from: classes.dex */
public class r {

    /* renamed from: a  reason: collision with root package name */
    private final Context f14148a;

    /* renamed from: b  reason: collision with root package name */
    private final l2.e f14149b;

    /* renamed from: c  reason: collision with root package name */
    private final s2.d f14150c;

    /* renamed from: d  reason: collision with root package name */
    private final x f14151d;

    /* renamed from: e  reason: collision with root package name */
    private final Executor f14152e;

    /* renamed from: f  reason: collision with root package name */
    private final t2.b f14153f;

    /* renamed from: g  reason: collision with root package name */
    private final u2.a f14154g;

    /* renamed from: h  reason: collision with root package name */
    private final u2.a f14155h;

    /* renamed from: i  reason: collision with root package name */
    private final s2.c f14156i;

    public r(Context context, l2.e eVar, s2.d dVar, x xVar, Executor executor, t2.b bVar, u2.a aVar, u2.a aVar2, s2.c cVar) {
        this.f14148a = context;
        this.f14149b = eVar;
        this.f14150c = dVar;
        this.f14151d = xVar;
        this.f14152e = executor;
        this.f14153f = bVar;
        this.f14154g = aVar;
        this.f14155h = aVar2;
        this.f14156i = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean l(k2.o oVar) {
        return Boolean.valueOf(this.f14150c.m(oVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Iterable m(k2.o oVar) {
        return this.f14150c.C(oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object n(Iterable iterable, k2.o oVar, long j10) {
        this.f14150c.L(iterable);
        this.f14150c.s(oVar, this.f14154g.a() + j10);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object o(Iterable iterable) {
        this.f14150c.f(iterable);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object p() {
        this.f14156i.a();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object q(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            this.f14156i.c(((Integer) entry.getValue()).intValue(), c.b.INVALID_PAYLOD, (String) entry.getKey());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object r(k2.o oVar, long j10) {
        this.f14150c.s(oVar, this.f14154g.a() + j10);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object s(k2.o oVar, int i10) {
        this.f14151d.b(oVar, i10 + 1);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(final k2.o oVar, final int i10, Runnable runnable) {
        try {
            try {
                t2.b bVar = this.f14153f;
                final s2.d dVar = this.f14150c;
                Objects.requireNonNull(dVar);
                bVar.g(new b.a() { // from class: r2.i
                    @Override // t2.b.a
                    public final Object a() {
                        return Integer.valueOf(s2.d.this.d());
                    }
                });
                if (k()) {
                    u(oVar, i10);
                } else {
                    this.f14153f.g(new b.a() { // from class: r2.j
                        @Override // t2.b.a
                        public final Object a() {
                            Object s9;
                            s9 = r.this.s(oVar, i10);
                            return s9;
                        }
                    });
                }
            } catch (t2.a unused) {
                this.f14151d.b(oVar, i10 + 1);
            }
        } finally {
            runnable.run();
        }
    }

    public k2.i j(l2.m mVar) {
        t2.b bVar = this.f14153f;
        final s2.c cVar = this.f14156i;
        Objects.requireNonNull(cVar);
        return mVar.b(k2.i.a().i(this.f14154g.a()).k(this.f14155h.a()).j("GDT_CLIENT_METRICS").h(new k2.h(i2.b.b("proto"), ((n2.a) bVar.g(new b.a() { // from class: r2.h
            @Override // t2.b.a
            public final Object a() {
                return s2.c.this.b();
            }
        })).f())).d());
    }

    boolean k() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f14148a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public l2.g u(final k2.o oVar, int i10) {
        l2.g a10;
        l2.m a11 = this.f14149b.a(oVar.b());
        long j10 = 0;
        l2.g e10 = l2.g.e(0L);
        while (true) {
            final long j11 = j10;
            while (((Boolean) this.f14153f.g(new b.a() { // from class: r2.k
                @Override // t2.b.a
                public final Object a() {
                    Boolean l10;
                    l10 = r.this.l(oVar);
                    return l10;
                }
            })).booleanValue()) {
                final Iterable<s2.k> iterable = (Iterable) this.f14153f.g(new b.a() { // from class: r2.l
                    @Override // t2.b.a
                    public final Object a() {
                        Iterable m10;
                        m10 = r.this.m(oVar);
                        return m10;
                    }
                });
                if (!iterable.iterator().hasNext()) {
                    return e10;
                }
                if (a11 == null) {
                    o2.a.b("Uploader", "Unknown backend for %s, deleting event batch for it...", oVar);
                    a10 = l2.g.a();
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (s2.k kVar : iterable) {
                        arrayList.add(kVar.b());
                    }
                    if (oVar.e()) {
                        arrayList.add(j(a11));
                    }
                    a10 = a11.a(l2.f.a().b(arrayList).c(oVar.c()).a());
                }
                e10 = a10;
                if (e10.c() == g.a.TRANSIENT_ERROR) {
                    this.f14153f.g(new b.a() { // from class: r2.m
                        @Override // t2.b.a
                        public final Object a() {
                            Object n10;
                            n10 = r.this.n(iterable, oVar, j11);
                            return n10;
                        }
                    });
                    this.f14151d.a(oVar, i10 + 1, true);
                    return e10;
                }
                this.f14153f.g(new b.a() { // from class: r2.n
                    @Override // t2.b.a
                    public final Object a() {
                        Object o10;
                        o10 = r.this.o(iterable);
                        return o10;
                    }
                });
                if (e10.c() == g.a.OK) {
                    j10 = Math.max(j11, e10.b());
                    if (oVar.e()) {
                        this.f14153f.g(new b.a() { // from class: r2.o
                            @Override // t2.b.a
                            public final Object a() {
                                Object p10;
                                p10 = r.this.p();
                                return p10;
                            }
                        });
                    }
                } else if (e10.c() == g.a.INVALID_PAYLOAD) {
                    final HashMap hashMap = new HashMap();
                    for (s2.k kVar2 : iterable) {
                        String j12 = kVar2.b().j();
                        hashMap.put(j12, !hashMap.containsKey(j12) ? 1 : Integer.valueOf(((Integer) hashMap.get(j12)).intValue() + 1));
                    }
                    this.f14153f.g(new b.a() { // from class: r2.p
                        @Override // t2.b.a
                        public final Object a() {
                            Object q10;
                            q10 = r.this.q(hashMap);
                            return q10;
                        }
                    });
                }
            }
            this.f14153f.g(new b.a() { // from class: r2.q
                @Override // t2.b.a
                public final Object a() {
                    Object r9;
                    r9 = r.this.r(oVar, j11);
                    return r9;
                }
            });
            return e10;
        }
    }

    public void v(final k2.o oVar, final int i10, final Runnable runnable) {
        this.f14152e.execute(new Runnable() { // from class: r2.g
            @Override // java.lang.Runnable
            public final void run() {
                r.this.t(oVar, i10, runnable);
            }
        });
    }
}
