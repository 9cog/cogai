package defpackage;

import android.database.Cursor;
import android.util.Log;
import androidx.work.impl.WorkDatabase;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: asv  reason: default package */
/* loaded from: classes.dex */
public final class asv extends ofb implements ofx {
    int a;
    final /* synthetic */ icw b;
    private final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public asv(icw icwVar, oei oeiVar, int i) {
        super(2, oeiVar);
        this.c = i;
        this.b = icwVar;
    }

    @Override // defpackage.ofx
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        if (this.c != 0) {
            return ((asv) c((okh) obj, (oei) obj2)).b(ocn.a);
        }
        return ((asv) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [oeo, java.lang.Object] */
    @Override // defpackage.oev
    public final Object b(Object obj) {
        final wn asrVar;
        if (this.c != 0) {
            oeq oeqVar = oeq.a;
            int i = this.a;
            obr.k(obj);
            if (i == 0) {
                icw icwVar = this.b;
                this.a = 1;
                obj = icwVar.a(this);
                if (obj == oeqVar) {
                    return oeqVar;
                }
            }
            return obj;
        }
        oeq oeqVar2 = oeq.a;
        try {
            if (this.a != 0) {
                obr.k(obj);
            } else {
                obr.k(obj);
                icw icwVar2 = this.b;
                ?? r2 = icwVar2.f;
                asv asvVar = new asv(icwVar2, null, 1, null);
                this.a = 1;
                obj = ogo.u(r2, asvVar, this);
                if (obj == oeqVar2) {
                    return oeqVar2;
                }
            }
            asrVar = (wn) obj;
        } catch (asm e) {
            asrVar = new ast(e.a);
        } catch (CancellationException unused) {
            asrVar = new asr(null);
        } catch (Throwable th) {
            String str = ata.a;
            apt.b();
            Log.e(str, "Unexpected error in WorkerWrapper", th);
            asrVar = new asr(null);
        }
        final icw icwVar3 = this.b;
        Object f = ((agp) icwVar3.a).f(new Callable() { // from class: asu
            /* JADX WARN: Type inference failed for: r1v22, types: [java.lang.Object, awq] */
            /* JADX WARN: Type inference failed for: r1v25, types: [java.lang.Object, awq] */
            /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, awq] */
            /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, awq] */
            /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object, awq] */
            /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object, awq] */
            /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, awq] */
            /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object, awq] */
            /* JADX WARN: Type inference failed for: r6v8, types: [java.lang.Object, awq] */
            /* JADX WARN: Type inference failed for: r9v22, types: [java.lang.Object, avq] */
            /* JADX WARN: Type inference failed for: r9v8, types: [java.lang.Object, awq] */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                boolean z;
                icw icwVar4 = icwVar3;
                wn wnVar = wn.this;
                boolean z2 = true;
                if (wnVar instanceof ass) {
                    yf yfVar = ((ass) wnVar).a;
                    ?? r1 = icwVar4.c;
                    Object obj2 = icwVar4.e;
                    Object obj3 = icwVar4.a;
                    String str2 = (String) obj2;
                    aqg a = r1.a(str2);
                    ((WorkDatabase) obj3).D().a(str2);
                    if (a != null) {
                        if (a == aqg.RUNNING) {
                            if (yfVar instanceof apr) {
                                String str3 = ata.a;
                                apt.b();
                                Log.i(str3, "Worker result SUCCESS for ".concat((String) icwVar4.j));
                                if (((awp) icwVar4.g).e()) {
                                    icwVar4.c();
                                } else {
                                    icwVar4.c.m(aqg.SUCCEEDED, (String) icwVar4.e);
                                    ogo.c(yfVar, "null cannot be cast to non-null type androidx.work.ListenableWorker.Result.Success");
                                    apa apaVar = ((apr) yfVar).a;
                                    ogo.d(apaVar, "success.outputData");
                                    icwVar4.c.i((String) icwVar4.e, apaVar);
                                    ?? r9 = icwVar4.k;
                                    Object obj4 = icwVar4.e;
                                    long currentTimeMillis = System.currentTimeMillis();
                                    for (String str4 : r9.a((String) obj4)) {
                                        if (icwVar4.c.a(str4) == aqg.BLOCKED) {
                                            Object obj5 = icwVar4.k;
                                            agx a2 = agx.a("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
                                            a2.g(1, str4);
                                            avs avsVar = (avs) obj5;
                                            avsVar.a.o();
                                            Cursor p = wl.p(avsVar.a, a2, false);
                                            try {
                                                if (p.moveToFirst() && p.getInt(0) != 0) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                if (z) {
                                                    String str5 = ata.a;
                                                    apt.b();
                                                    Log.i(str5, "Setting status to enqueued for ".concat(String.valueOf(str4)));
                                                    icwVar4.c.m(aqg.ENQUEUED, str4);
                                                    icwVar4.c.h(str4, currentTimeMillis);
                                                }
                                            } finally {
                                                p.close();
                                                a2.j();
                                            }
                                        }
                                    }
                                }
                            } else if (yfVar instanceof apq) {
                                String str6 = ata.a;
                                apt.b();
                                Log.i(str6, "Worker result RETRY for ".concat((String) icwVar4.j));
                                icwVar4.b(-256);
                            } else {
                                String str7 = ata.a;
                                apt.b();
                                Log.i(str7, "Worker result FAILURE for ".concat((String) icwVar4.j));
                                if (((awp) icwVar4.g).e()) {
                                    icwVar4.c();
                                } else {
                                    if (yfVar == null) {
                                        yfVar = new app();
                                    }
                                    icwVar4.d(yfVar);
                                }
                            }
                        } else if (!a.a()) {
                            icwVar4.b(-512);
                        }
                    }
                    z2 = false;
                } else {
                    if (wnVar instanceof asr) {
                        icwVar4.d(((asr) wnVar).a);
                    } else if (wnVar instanceof ast) {
                        int i2 = ((ast) wnVar).a;
                        aqg a3 = icwVar4.c.a((String) icwVar4.e);
                        if (a3 != null && !a3.a()) {
                            String str8 = ata.a;
                            apt.b();
                            String str9 = (String) icwVar4.e;
                            Objects.toString(a3);
                            icwVar4.c.m(aqg.ENQUEUED, (String) icwVar4.e);
                            icwVar4.c.j((String) icwVar4.e, i2);
                            icwVar4.c.l((String) icwVar4.e, -1L);
                        } else {
                            String str10 = ata.a;
                            apt.b();
                            String str11 = (String) icwVar4.e;
                            Objects.toString(a3);
                        }
                    } else {
                        throw new obz();
                    }
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            }
        });
        ogo.d(f, "workDatabase.runInTransa…          }\n            )");
        return f;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        if (this.c != 0) {
            return new asv(this.b, oeiVar, 1, null);
        }
        return new asv(this.b, oeiVar, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public asv(icw icwVar, oei oeiVar, int i, byte[] bArr) {
        super(2, oeiVar);
        this.c = i;
        this.b = icwVar;
    }
}
