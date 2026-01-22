package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: ate  reason: default package */
/* loaded from: classes.dex */
public final class ate implements arj, aue, aqt {
    private static final String b = apt.a("GreedyScheduler");
    Boolean a;
    private final Context c;
    private final atc e;
    private boolean f;
    private final arh i;
    private final aot j;
    private final atg l;
    private final anm m;
    private final bdx n;
    private final csx o;
    private final Map d = new HashMap();
    private final Object g = new Object();
    private final arn h = abo.g();
    private final Map k = new HashMap();

    public ate(Context context, aot aotVar, osh oshVar, arh arhVar, csx csxVar, anm anmVar) {
        this.c = context;
        bdx bdxVar = aotVar.j;
        this.e = new atc(this, bdxVar);
        this.l = new atg(bdxVar, csxVar);
        this.m = anmVar;
        this.n = new bdx(oshVar);
        this.j = aotVar;
        this.i = arhVar;
        this.o = csxVar;
    }

    private final void f() {
        this.a = Boolean.valueOf(axx.a(this.c, this.j));
    }

    private final void g() {
        if (!this.f) {
            this.i.a(this);
            this.f = true;
        }
    }

    @Override // defpackage.aqt
    public final void a(awe aweVar, boolean z) {
        olm olmVar;
        bdx c = this.h.c(aweVar);
        if (c != null) {
            this.l.a(c);
        }
        synchronized (this.g) {
            olmVar = (olm) this.d.remove(aweVar);
        }
        if (olmVar != null) {
            apt.b();
            Objects.toString(aweVar);
            olmVar.s(null);
        }
        if (!z) {
            synchronized (this.g) {
                this.k.remove(aweVar);
            }
        }
    }

    @Override // defpackage.arj
    public final void b(String str) {
        Runnable runnable;
        if (this.a == null) {
            f();
        }
        if (!this.a.booleanValue()) {
            apt.b();
            Log.i(b, "Ignoring schedule request in non-main process");
            return;
        }
        g();
        apt.b();
        atc atcVar = this.e;
        if (atcVar != null && (runnable = (Runnable) atcVar.b.remove(str)) != null) {
            atcVar.c.h(runnable);
        }
        for (bdx bdxVar : this.h.a(str)) {
            this.l.a(bdxVar);
            wn.T(this.o, bdxVar);
        }
    }

    @Override // defpackage.arj
    public final void c(awp... awpVarArr) {
        long max;
        if (this.a == null) {
            f();
        }
        if (!this.a.booleanValue()) {
            apt.b();
            Log.i(b, "Ignoring schedule request in a secondary process");
            return;
        }
        g();
        HashSet<awp> hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (awp awpVar : awpVarArr) {
            if (!this.h.b(wn.P(awpVar))) {
                synchronized (this.g) {
                    awe P = wn.P(awpVar);
                    atd atdVar = (atd) this.k.get(P);
                    if (atdVar == null) {
                        int i = awpVar.k;
                        aaw aawVar = this.j.h;
                        atdVar = new atd(i, System.currentTimeMillis());
                        this.k.put(P, atdVar);
                    }
                    max = atdVar.b + (Math.max((awpVar.k - atdVar.a) - 5, 0) * 30000);
                }
                long max2 = Math.max(awpVar.a(), max);
                aaw aawVar2 = this.j.h;
                long currentTimeMillis = System.currentTimeMillis();
                if (awpVar.b == aqg.ENQUEUED) {
                    if (currentTimeMillis < max2) {
                        atc atcVar = this.e;
                        if (atcVar != null) {
                            Runnable runnable = (Runnable) atcVar.b.remove(awpVar.a);
                            if (runnable != null) {
                                atcVar.c.h(runnable);
                            }
                            atb atbVar = new atb(atcVar, awpVar);
                            atcVar.b.put(awpVar.a, atbVar);
                            atcVar.c.i(max2 - System.currentTimeMillis(), atbVar);
                        }
                    } else if (awpVar.c()) {
                        aow aowVar = awpVar.j;
                        if (aowVar.e) {
                            apt.b();
                            Objects.toString(awpVar);
                        } else if (aowVar.b()) {
                            apt.b();
                            Objects.toString(awpVar);
                        } else {
                            hashSet.add(awpVar);
                            hashSet2.add(awpVar.a);
                        }
                    } else if (!this.h.b(wn.P(awpVar))) {
                        apt.b();
                        String str = awpVar.a;
                        bdx e = this.h.e(awpVar);
                        this.l.b(e);
                        this.o.B(e);
                    }
                }
            }
        }
        synchronized (this.g) {
            if (!hashSet.isEmpty()) {
                TextUtils.join(",", hashSet2);
                apt.b();
                for (awp awpVar2 : hashSet) {
                    awe P2 = wn.P(awpVar2);
                    if (!this.d.containsKey(P2)) {
                        this.d.put(P2, aul.a(this.n, awpVar2, (okd) this.m.c, this));
                    }
                }
            }
        }
    }

    @Override // defpackage.arj
    public final boolean d() {
        return false;
    }

    @Override // defpackage.aue
    public final void e(awp awpVar, wn wnVar) {
        boolean z = wnVar instanceof atw;
        awe P = wn.P(awpVar);
        if (z) {
            if (!this.h.b(P)) {
                apt.b();
                Objects.toString(P);
                P.toString();
                bdx d = this.h.d(P);
                this.l.b(d);
                this.o.B(d);
                return;
            }
            return;
        }
        apt.b();
        Objects.toString(P);
        P.toString();
        bdx c = this.h.c(P);
        if (c != null) {
            this.l.a(c);
            this.o.C(c, ((atx) wnVar).a);
        }
    }
}
