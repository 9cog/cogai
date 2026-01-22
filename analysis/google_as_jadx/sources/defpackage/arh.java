package defpackage;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
/* compiled from: PG */
/* renamed from: arh  reason: default package */
/* loaded from: classes.dex */
public final class arh {
    private static final String g = apt.a("Processor");
    public final WorkDatabase a;
    private final Context h;
    private final aot i;
    private final anm k;
    private final Map j = new HashMap();
    public final Map b = new HashMap();
    public final Set d = new HashSet();
    public final List e = new ArrayList();
    public final Object f = new Object();
    public final Map c = new HashMap();

    public arh(Context context, aot aotVar, anm anmVar, WorkDatabase workDatabase) {
        this.h = context;
        this.i = aotVar;
        this.k = anmVar;
        this.a = workDatabase;
    }

    public static void f(icw icwVar, int i) {
        if (icwVar != null) {
            ((olt) icwVar.f).s(new asm(i));
            apt.b();
            return;
        }
        apt.b();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.concurrent.Executor, java.lang.Object] */
    private final void h(final awe aweVar) {
        this.k.a.execute(new Runnable() { // from class: are
            @Override // java.lang.Runnable
            public final void run() {
                arh arhVar = arh.this;
                Object obj = arhVar.f;
                awe aweVar2 = aweVar;
                synchronized (obj) {
                    for (aqt aqtVar : arhVar.e) {
                        aqtVar.a(aweVar2, false);
                    }
                }
            }
        });
    }

    public final void a(aqt aqtVar) {
        synchronized (this.f) {
            this.e.add(aqtVar);
        }
    }

    public final void b(aqt aqtVar) {
        synchronized (this.f) {
            this.e.remove(aqtVar);
        }
    }

    public final boolean c(String str) {
        boolean z;
        synchronized (this.f) {
            if (e(str) != null) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public final icw d(String str) {
        boolean z;
        icw icwVar = (icw) this.b.remove(str);
        if (icwVar != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            icwVar = (icw) this.j.remove(str);
        }
        this.c.remove(str);
        if (z) {
            synchronized (this.f) {
                if (this.b.isEmpty()) {
                    Context context = this.h;
                    int i = avp.k;
                    Intent intent = new Intent(context, SystemForegroundService.class);
                    intent.setAction("ACTION_STOP_FOREGROUND");
                    this.h.startService(intent);
                }
            }
        }
        return icwVar;
    }

    public final icw e(String str) {
        icw icwVar = (icw) this.b.get(str);
        if (icwVar == null) {
            return (icw) this.j.get(str);
        }
        return icwVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.concurrent.Executor, java.lang.Object] */
    public final boolean g(bdx bdxVar) {
        Object obj = bdxVar.a;
        awe aweVar = (awe) obj;
        final String str = aweVar.a;
        final ArrayList arrayList = new ArrayList();
        awp awpVar = (awp) this.a.f(new Callable() { // from class: arf
            @Override // java.util.concurrent.Callable
            public final Object call() {
                arh arhVar = arh.this;
                axk F = arhVar.a.F();
                String str2 = str;
                arrayList.addAll(F.a(str2));
                return arhVar.a.E().b(str2);
            }
        });
        if (awpVar == null) {
            apt.b();
            String str2 = g;
            Objects.toString(obj);
            Log.w(str2, "Didn't find WorkSpec for id ".concat(String.valueOf(obj)));
            h(aweVar);
            return false;
        }
        synchronized (this.f) {
            if (c(str)) {
                Set set = (Set) this.c.get(str);
                if (((awe) ((bdx) set.iterator().next()).a).b == ((awe) obj).b) {
                    set.add(bdxVar);
                    apt.b();
                    Objects.toString(obj);
                } else {
                    h((awe) obj);
                }
            } else if (awpVar.t != ((awe) obj).b) {
                h((awe) obj);
            } else {
                final icw icwVar = new icw(new anx(this.h, this.i, this.k, this.a, awpVar, arrayList));
                final man g2 = yf.g(((oec) ((anm) icwVar.i).c).plus(new olo()), new asv(icwVar, null, 0));
                g2.c(new Runnable() { // from class: arg
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z;
                        man manVar = g2;
                        icw icwVar2 = icwVar;
                        try {
                            z = ((Boolean) manVar.get()).booleanValue();
                        } catch (InterruptedException | ExecutionException unused) {
                            z = true;
                        }
                        arh arhVar = arh.this;
                        synchronized (arhVar.f) {
                            awe P = wn.P((awp) icwVar2.g);
                            String str3 = P.a;
                            if (arhVar.e(str3) == icwVar2) {
                                arhVar.d(str3);
                            }
                            apt.b();
                            arhVar.getClass().getSimpleName();
                            for (aqt aqtVar : arhVar.e) {
                                aqtVar.a(P, z);
                            }
                        }
                    }
                }, this.k.a);
                this.j.put(str, icwVar);
                HashSet hashSet = new HashSet();
                hashSet.add(bdxVar);
                this.c.put(str, hashSet);
                apt.b();
                getClass().getSimpleName();
                Objects.toString(obj);
                return true;
            }
            return false;
        }
    }
}
