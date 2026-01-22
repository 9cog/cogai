package defpackage;

import android.content.pm.PackageManager;
import com.google.android.apps.miphone.aiai.actions.data.ActionInvocationDatabase;
import j$.util.Optional;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
/* compiled from: PG */
/* renamed from: bmo  reason: default package */
/* loaded from: classes.dex */
public final class bmo implements bma {
    public static final lph a;
    public final ActionInvocationDatabase b;
    public boolean c;
    private final maq d;
    private final okh e;
    private long f;
    private final Map g;

    static {
        lph lphVar = fmf.a;
        ogo.d(lphVar, "textClassifier(...)");
        a = lphVar;
    }

    public bmo(PackageManager packageManager, ActionInvocationDatabase actionInvocationDatabase, maq maqVar, okh okhVar) {
        ogo.e(packageManager, "packageManager");
        ogo.e(actionInvocationDatabase, "actionInvocationDb");
        this.b = actionInvocationDatabase;
        this.d = maqVar;
        this.e = okhVar;
        this.f = -1L;
        this.g = new LinkedHashMap();
    }

    private final synchronized void j() {
        this.b.A().a();
        this.b.z().d();
        a.l().s("ActionInvocationDataManager - All stored data in DB was cleared.");
    }

    private final synchronized void k(String str) {
        this.b.z().c(str);
        this.g.remove(str);
        a.l().v("ActionInvocationDataManager - ActionInvocation %s removed.", str);
    }

    private final synchronized void l() {
        long j;
        blk c = this.b.A().c();
        if (c != null) {
            j = c.b;
        } else {
            j = -1;
        }
        this.f = j;
        List<bla> b = this.b.z().b();
        if (b != null) {
            for (bla blaVar : b) {
                this.g.put(blaVar.a, blaVar);
            }
        }
        if (this.f <= 0 && !this.g.isEmpty()) {
            ((lpe) a.h()).B("ActionInvocationDataManager - Data error from disk [%d, %d], start from scratch.", this.f, this.g.size());
            g();
        }
        this.c = true;
        a.l().t("ActionInvocationDataManager - Loaded %s ActionInvocation data entries from disk.", this.g.size());
    }

    private final synchronized void m(bla blaVar) {
        bla a2 = bla.a(blaVar, 0.0d, 7);
        this.b.z().f(a2);
        this.g.put(blaVar.a, a2);
        a.l().v("ActionInvocationDataManager - ActionInvocation %s set.", a2);
    }

    private final synchronized void n(long j) {
        this.b.A().b(new blk("action_invocations", j));
        this.f = j;
        a.l().u("ActionInvocationDataManager - Cache data refreshed at %d.", j);
    }

    @Override // defpackage.bma
    public final int a() {
        if (this.c) {
            return this.g.size();
        }
        return this.b.z().a();
    }

    @Override // defpackage.bma
    public final synchronized void b(long j) {
        if (j > this.f) {
            long timeInMillis = Calendar.getInstance().getTimeInMillis();
            if (!this.c) {
                l();
            }
            if (this.g.isEmpty()) {
                n(j);
                return;
            }
            int a2 = bkr.a(this.f, j);
            if (a2 > 0) {
                long timeInMillis2 = Calendar.getInstance().getTimeInMillis() - 2592000000L;
                for (ocb ocbVar : obr.K(this.g)) {
                    String str = (String) ocbVar.a;
                    bla blaVar = (bla) ocbVar.b;
                    bla a3 = bla.a(blaVar, bkr.c(a2, blaVar.b), 5);
                    if (a3.b >= 1.0E-6d && a3.c >= timeInMillis2) {
                        m(a3);
                    }
                    k(str);
                }
                a.l().B("ActionInvocationDataManager cache refreshed, time took : %d ms, current number of app profiles : %d", Calendar.getInstance().getTimeInMillis() - timeInMillis, this.g.size());
                if (this.g.size() > 3000) {
                    ogl.s(this.e, null, null, new bmn(this, ((bla) ((ocb) obr.ap(obr.K(this.g), new bmm()).get(((int) Math.floor(300.0d)) - 1)).b).c, null), 3);
                }
                n(j);
            }
        }
    }

    @Override // defpackage.bma
    public final boolean c() {
        return this.c;
    }

    @Override // defpackage.ekd
    public final synchronized man d(final int i) {
        man b;
        b = this.d.b(new Callable() { // from class: bml
            @Override // java.util.concurrent.Callable
            public final Object call() {
                bmo bmoVar = bmo.this;
                if (!bmoVar.i(i)) {
                    return false;
                }
                bmoVar.g();
                return true;
            }
        });
        ogo.d(b, "submit(...)");
        return b;
    }

    @Override // defpackage.ekd
    public final synchronized man e(final int i, final long j, final long j2) {
        man b;
        b = this.d.b(new Callable() { // from class: bmk
            @Override // java.util.concurrent.Callable
            public final Object call() {
                bmo bmoVar = bmo.this;
                if (!bmoVar.i(i)) {
                    return false;
                }
                long j3 = j2;
                long j4 = j;
                bmoVar.h();
                bmoVar.b.z().e(j4, j3);
                bmoVar.c = false;
                bmo.a.l().C("ActionInvocationDataManager - DB data cleared between [%d,%d).", j4, j3);
                return true;
            }
        });
        ogo.d(b, "submit(...)");
        return b;
    }

    @Override // defpackage.ekd
    public final /* synthetic */ Optional f() {
        return Optional.empty();
    }

    public final synchronized void g() {
        h();
        j();
    }

    public final synchronized void h() {
        this.g.clear();
        this.f = -1L;
        this.c = false;
        a.l().s("ActionInvocationDataManager - All stored data in memory was cleared.");
    }

    @Override // defpackage.ekd
    public final synchronized boolean i(int i) {
        return a.j(i);
    }
}
