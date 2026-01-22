package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.os.Trace;
import android.util.Log;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
/* compiled from: PG */
/* renamed from: icw  reason: default package */
/* loaded from: classes.dex */
public final class icw {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final Object k;

    public icw(nzn nznVar, ihb ihbVar, iet ietVar, kzi kziVar, kzi kziVar2, kzi kziVar3, kzi kziVar4, kzi kziVar5, huz huzVar, kzi kziVar6, kzi kziVar7) {
        this.k = nznVar;
        this.a = ihbVar;
        this.b = ietVar;
        this.c = kziVar;
        this.d = kziVar2;
        this.e = kziVar3;
        this.f = kziVar4;
        this.g = kziVar5;
        this.h = huzVar;
        this.i = kziVar6;
        this.j = kziVar7;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003d  */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.util.Collection, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.util.concurrent.Executor, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(oei oeiVar) {
        asw aswVar;
        int i;
        apj apjVar;
        apa a;
        final icw icwVar = this;
        try {
            if (oeiVar instanceof asw) {
                aswVar = (asw) oeiVar;
                int i2 = aswVar.b;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    aswVar.b = i2 - Integer.MIN_VALUE;
                    Object obj = aswVar.a;
                    oeq oeqVar = oeq.a;
                    i = aswVar.b;
                    if (i == 0) {
                        if (i == 1) {
                            icwVar = aswVar.d;
                            obr.k(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        obr.k(obj);
                        Object obj2 = icwVar.g;
                        boolean isEnabled = Trace.isEnabled();
                        awp awpVar = (awp) obj2;
                        String str = awpVar.x;
                        if (isEnabled && str != null) {
                            int hashCode = awpVar.hashCode();
                            String n = wr.n(str);
                            ogo.e(n, "methodName");
                            Trace.beginAsyncSection(n, hashCode);
                        }
                        Boolean bool = (Boolean) ((agp) icwVar.a).f(new Callable(icwVar) { // from class: asq
                            public final /* synthetic */ icw a;

                            {
                                this.a = icwVar;
                            }

                            /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Object, awq] */
                            /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, awq] */
                            /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, awq] */
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                boolean z = false;
                                if (r2 != 0) {
                                    awp awpVar2 = (awp) this.a.g;
                                    if (awpVar2.b != aqg.ENQUEUED) {
                                        String str2 = ata.a;
                                        apt.b();
                                        return true;
                                    } else if ((awpVar2.e() || awpVar2.d()) && System.currentTimeMillis() < awpVar2.a()) {
                                        apt.b();
                                        String str3 = ata.a;
                                        return true;
                                    } else {
                                        return false;
                                    }
                                }
                                icw icwVar2 = this.a;
                                if (icwVar2.c.a((String) icwVar2.e) == aqg.ENQUEUED) {
                                    icwVar2.c.m(aqg.RUNNING, (String) icwVar2.e);
                                    Object obj3 = icwVar2.c;
                                    Object obj4 = icwVar2.e;
                                    axj axjVar = (axj) obj3;
                                    axjVar.a.o();
                                    akg d = axjVar.f.d();
                                    d.g(1, (String) obj4);
                                    try {
                                        ((axj) obj3).a.p();
                                        d.a();
                                        ((axj) obj3).a.s();
                                        ((axj) obj3).a.q();
                                        axjVar.f.f(d);
                                        icwVar2.c.j((String) icwVar2.e, -256);
                                        z = true;
                                    } catch (Throwable th) {
                                        axjVar.f.f(d);
                                        throw th;
                                    }
                                }
                                return Boolean.valueOf(z);
                            }
                        });
                        ogo.d(bool, "shouldExit");
                        if (!bool.booleanValue()) {
                            awp awpVar2 = (awp) icwVar.g;
                            if (awpVar2.e()) {
                                a = awpVar2.e;
                            } else {
                                String str2 = awpVar2.d;
                                ogo.e(str2, "className");
                                ogo.e(str2, "className");
                                String str3 = apk.a;
                                ogo.e(str2, "className");
                                try {
                                    Object newInstance = Class.forName(str2).getDeclaredConstructor(null).newInstance(null);
                                    ogo.c(newInstance, "null cannot be cast to non-null type androidx.work.InputMerger");
                                    apjVar = (apj) newInstance;
                                } catch (Exception e) {
                                    apt.b();
                                    Log.e(apk.a, "Trouble instantiating ".concat(String.valueOf(str2)), e);
                                    apjVar = null;
                                }
                                if (apjVar == null) {
                                    String str4 = ata.a;
                                    apt.b();
                                    Log.e(str4, "Could not create Input Merger ".concat(String.valueOf(((awp) icwVar.g).d)));
                                    return new asr(null);
                                }
                                List N = obr.N(((awp) icwVar.g).e);
                                Object obj3 = icwVar.c;
                                Object obj4 = icwVar.e;
                                agx a2 = agx.a("SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
                                a2.g(1, (String) obj4);
                                axj axjVar = (axj) obj3;
                                axjVar.a.o();
                                Cursor p = wl.p(axjVar.a, a2, false);
                                try {
                                    ArrayList arrayList = new ArrayList(p.getCount());
                                    while (p.moveToNext()) {
                                        arrayList.add(apa.a(p.getBlob(0)));
                                    }
                                    p.close();
                                    a2.j();
                                    a = apjVar.a(obr.am(N, arrayList));
                                } catch (Throwable th) {
                                    p.close();
                                    a2.j();
                                    throw th;
                                }
                            }
                            apa apaVar = a;
                            Object obj5 = icwVar.e;
                            ?? r13 = icwVar.d;
                            Object obj6 = icwVar.b;
                            Object obj7 = icwVar.i;
                            UUID fromString = UUID.fromString((String) obj5);
                            int i3 = ayh.a;
                            aot aotVar = (aot) obj6;
                            WorkerParameters workerParameters = new WorkerParameters(fromString, apaVar, r13, aotVar.a, aotVar.b, (anm) obj7, aotVar.d, new ayg((WorkDatabase) icwVar.a));
                            try {
                                aps c = ((aot) icwVar.b).d.c((Context) icwVar.h, ((awp) icwVar.g).c, workerParameters);
                                c.e = true;
                                oel oelVar = aswVar.e().get(olm.c);
                                ogo.b(oelVar);
                                olm olmVar = (olm) oelVar;
                                olmVar.q(new asx(c, isEnabled, str, icwVar));
                                Object f = ((agp) icwVar.a).f(new Callable(icwVar) { // from class: asq
                                    public final /* synthetic */ icw a;

                                    {
                                        this.a = icwVar;
                                    }

                                    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Object, awq] */
                                    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, awq] */
                                    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, awq] */
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        boolean z = false;
                                        if (r2 != 0) {
                                            awp awpVar22 = (awp) this.a.g;
                                            if (awpVar22.b != aqg.ENQUEUED) {
                                                String str22 = ata.a;
                                                apt.b();
                                                return true;
                                            } else if ((awpVar22.e() || awpVar22.d()) && System.currentTimeMillis() < awpVar22.a()) {
                                                apt.b();
                                                String str32 = ata.a;
                                                return true;
                                            } else {
                                                return false;
                                            }
                                        }
                                        icw icwVar2 = this.a;
                                        if (icwVar2.c.a((String) icwVar2.e) == aqg.ENQUEUED) {
                                            icwVar2.c.m(aqg.RUNNING, (String) icwVar2.e);
                                            Object obj32 = icwVar2.c;
                                            Object obj42 = icwVar2.e;
                                            axj axjVar2 = (axj) obj32;
                                            axjVar2.a.o();
                                            akg d = axjVar2.f.d();
                                            d.g(1, (String) obj42);
                                            try {
                                                ((axj) obj32).a.p();
                                                d.a();
                                                ((axj) obj32).a.s();
                                                ((axj) obj32).a.q();
                                                axjVar2.f.f(d);
                                                icwVar2.c.j((String) icwVar2.e, -256);
                                                z = true;
                                            } catch (Throwable th2) {
                                                axjVar2.f.f(d);
                                                throw th2;
                                            }
                                        }
                                        return Boolean.valueOf(z);
                                    }
                                });
                                ogo.d(f, "workDatabase.runInTransa…e\n            }\n        )");
                                if (((Boolean) f).booleanValue() && !olmVar.u()) {
                                    api apiVar = workerParameters.f;
                                    ?? r4 = ((anm) icwVar.i).a;
                                    ogo.d(r4, "workTaskExecutor.getMainThreadExecutor()");
                                    okd p2 = okl.p(r4);
                                    asy asyVar = new asy(icwVar, c, apiVar, null);
                                    aswVar.d = icwVar;
                                    aswVar.b = 1;
                                    obj = ogo.u(p2, asyVar, aswVar);
                                    if (obj == oeqVar) {
                                        return oeqVar;
                                    }
                                }
                            } catch (Throwable unused) {
                                String str5 = ata.a;
                                apt.b();
                                Log.e(str5, "Could not create Worker ".concat(String.valueOf(((awp) icwVar.g).c)));
                                return new asr(null);
                            }
                        }
                        return new ast((byte[]) null);
                    }
                    yf yfVar = (yf) obj;
                    ogo.d(yfVar, "result");
                    return new ass(yfVar);
                }
            }
            if (i == 0) {
            }
            yf yfVar2 = (yf) obj;
            ogo.d(yfVar2, "result");
            return new ass(yfVar2);
        } catch (CancellationException e2) {
            String str6 = ata.a;
            apt.b();
            Log.i(str6, ((String) icwVar.j).concat(" was cancelled"), e2);
            throw e2;
        } catch (Throwable th2) {
            String str7 = ata.a;
            apt.b();
            Log.e(str7, ((String) icwVar.j).concat(" failed because it threw an exception/error"), th2);
            Object obj8 = icwVar.b;
            return new asr(null);
        }
        aswVar = new asw(icwVar, oeiVar);
        Object obj9 = aswVar.a;
        oeq oeqVar2 = oeq.a;
        i = aswVar.b;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, awq] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, awq] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, awq] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, awq] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, awq] */
    public final void b(int i) {
        this.c.m(aqg.ENQUEUED, (String) this.e);
        this.c.h((String) this.e, System.currentTimeMillis());
        this.c.g((String) this.e, ((awp) this.g).v);
        this.c.l((String) this.e, -1L);
        this.c.j((String) this.e, i);
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Object, awq] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object, awq] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, awq] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, awq] */
    public final void c() {
        this.c.h((String) this.e, System.currentTimeMillis());
        this.c.m(aqg.ENQUEUED, (String) this.e);
        Object obj = this.c;
        axj axjVar = (axj) obj;
        axjVar.a.o();
        akg d = axjVar.g.d();
        d.g(1, (String) this.e);
        try {
            ((axj) obj).a.p();
            d.a();
            ((axj) obj).a.s();
            ((axj) obj).a.q();
            axjVar.g.f(d);
            this.c.g((String) this.e, ((awp) this.g).v);
            Object obj2 = this.c;
            Object obj3 = this.e;
            axj axjVar2 = (axj) obj2;
            axjVar2.a.o();
            akg d2 = axjVar2.e.d();
            d2.g(1, (String) obj3);
            try {
                ((axj) obj2).a.p();
                d2.a();
                ((axj) obj2).a.s();
                ((axj) obj2).a.q();
                axjVar2.e.f(d2);
                this.c.l((String) this.e, -1L);
            } catch (Throwable th) {
                axjVar2.e.f(d2);
                throw th;
            }
        } catch (Throwable th2) {
            axjVar.g.f(d);
            throw th2;
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, awq] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, awq] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, awq] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, avq] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object, awq] */
    public final void d(yf yfVar) {
        List Q = obr.Q((String) this.e);
        while (!Q.isEmpty()) {
            String str = (String) obr.Y(Q);
            if (this.c.a(str) != aqg.CANCELLED) {
                this.c.m(aqg.FAILED, str);
            }
            Q.addAll(this.k.a(str));
        }
        apa apaVar = ((app) yfVar).a;
        ogo.d(apaVar, "failure.outputData");
        this.c.g((String) this.e, ((awp) this.g).v);
        this.c.i((String) this.e, apaVar);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.lang.Iterable] */
    public icw(anx anxVar) {
        Object obj = anxVar.f;
        this.g = obj;
        this.h = anxVar.b;
        String str = ((awp) obj).a;
        this.e = str;
        this.i = anxVar.e;
        this.b = anxVar.a;
        Object obj2 = anxVar.c;
        this.a = obj2;
        this.c = ((WorkDatabase) obj2).E();
        this.k = ((WorkDatabase) obj2).z();
        ?? r2 = anxVar.d;
        this.d = r2;
        this.j = "Work [ id=" + str + ", tags={ " + obr.aE(r2, ",", null, null, 0, null, null, 62) + " } ]";
        this.f = new olo();
    }

    public icw(obt obtVar, obt obtVar2, obt obtVar3, obt obtVar4, obt obtVar5, obt obtVar6, obt obtVar7, obt obtVar8, obt obtVar9, obt obtVar10, obt obtVar11) {
        obtVar.getClass();
        this.f = obtVar;
        obtVar2.getClass();
        this.k = obtVar2;
        obtVar3.getClass();
        this.j = obtVar3;
        obtVar4.getClass();
        this.e = obtVar4;
        obtVar5.getClass();
        this.i = obtVar5;
        obtVar6.getClass();
        this.h = obtVar6;
        obtVar7.getClass();
        this.g = obtVar7;
        obtVar8.getClass();
        this.a = obtVar8;
        obtVar9.getClass();
        this.d = obtVar9;
        obtVar10.getClass();
        this.b = obtVar10;
        obtVar11.getClass();
        this.c = obtVar11;
    }
}
