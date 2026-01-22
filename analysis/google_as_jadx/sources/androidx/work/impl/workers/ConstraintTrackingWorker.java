package androidx.work.impl.workers;

import android.content.Context;
import android.util.Log;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class ConstraintTrackingWorker extends CoroutineWorker {
    private final WorkerParameters f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        ogo.e(context, "appContext");
        ogo.e(workerParameters, "workerParameters");
        this.f = workerParameters;
    }

    @Override // androidx.work.CoroutineWorker
    public final Object b(oei oeiVar) {
        Executor d = d();
        ogo.d(d, "backgroundExecutor");
        return ogo.u(okl.p(d), new ayn(this, null), oeiVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ff  */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.concurrent.Executor, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(oei oeiVar) {
        ayq ayqVar;
        int i;
        ConstraintTrackingWorker constraintTrackingWorker;
        aps apsVar;
        int i2;
        if (oeiVar instanceof ayq) {
            ayqVar = (ayq) oeiVar;
            int i3 = ayqVar.d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ayqVar.d = i3 - Integer.MIN_VALUE;
                ayq ayqVar2 = ayqVar;
                Object obj = ayqVar2.b;
                oeq oeqVar = oeq.a;
                i = ayqVar2.d;
                if (i == 0) {
                    if (i == 1) {
                        apsVar = ayqVar2.a;
                        constraintTrackingWorker = ayqVar2.e;
                        try {
                            obr.k(obj);
                            apsVar = apsVar;
                        } catch (CancellationException e) {
                            e = e;
                            if (!constraintTrackingWorker.f()) {
                            }
                            if (!constraintTrackingWorker.f()) {
                            }
                            ((aps) apsVar).e(i2);
                            if (!(e instanceof aym)) {
                            }
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    String b = c().b("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
                    if (b != null && b.length() != 0) {
                        ask c = ask.c(this.b);
                        awq E = c.d.E();
                        String uuid = this.c.a.toString();
                        ogo.d(uuid, "id.toString()");
                        awp b2 = E.b(uuid);
                        if (b2 == null) {
                            return new app();
                        }
                        bdx bdxVar = new bdx(c.k);
                        if (!bdxVar.g(b2)) {
                            String str = ayx.a;
                            apt.b();
                            return new apq();
                        }
                        String str2 = ayx.a;
                        apt.b();
                        try {
                            aql aqlVar = this.c.e;
                            Context context = this.b;
                            ogo.d(context, "applicationContext");
                            aps c2 = aqlVar.c(context, b, this.f);
                            ?? r1 = this.f.g.a;
                            ogo.d(r1, "workerParameters.taskExecutor.mainThreadExecutor");
                            try {
                                okd p = okl.p(r1);
                                ayr ayrVar = new ayr(this, c2, bdxVar, b2, (oei) null, 0);
                                ayqVar2.e = this;
                                ayqVar2.a = c2;
                                ayqVar2.d = 1;
                                obj = ogo.u(p, ayrVar, ayqVar2);
                                if (obj != oeqVar) {
                                    constraintTrackingWorker = this;
                                    apsVar = c2;
                                } else {
                                    return oeqVar;
                                }
                            } catch (CancellationException e2) {
                                e = e2;
                                constraintTrackingWorker = this;
                                apsVar = c2;
                                if (!constraintTrackingWorker.f() || (e instanceof aym)) {
                                    if (!constraintTrackingWorker.f()) {
                                        i2 = constraintTrackingWorker.d.get();
                                    } else if (e instanceof aym) {
                                        i2 = ((aym) e).a;
                                    } else {
                                        throw new IllegalStateException("Unreachable");
                                    }
                                    ((aps) apsVar).e(i2);
                                }
                                if (!(e instanceof aym)) {
                                    return new apq();
                                }
                                throw e;
                            }
                        } catch (Throwable unused) {
                            apt.b();
                            return new app();
                        }
                    } else {
                        String str3 = ayx.a;
                        apt.b();
                        Log.e(str3, "No worker to delegate to.");
                        return new app();
                    }
                }
                return (yf) obj;
            }
        }
        ayqVar = new ayq(this, oeiVar);
        ayq ayqVar22 = ayqVar;
        Object obj2 = ayqVar22.b;
        oeq oeqVar2 = oeq.a;
        i = ayqVar22.d;
        if (i == 0) {
        }
        return (yf) obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(aps apsVar, bdx bdxVar, awp awpVar, oei oeiVar) {
        ayo ayoVar;
        int i;
        if (oeiVar instanceof ayo) {
            ayoVar = (ayo) oeiVar;
            int i2 = ayoVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ayoVar.c = i2 - Integer.MIN_VALUE;
                Object obj = ayoVar.a;
                oeq oeqVar = oeq.a;
                i = ayoVar.c;
                if (i == 0) {
                    if (i == 1) {
                        obr.k(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    ayp aypVar = new ayp(apsVar, bdxVar, awpVar, null);
                    ayoVar.c = 1;
                    obj = ogy.T(aypVar, ayoVar);
                    if (obj == oeqVar) {
                        return oeqVar;
                    }
                }
                ogo.d(obj, "delegate: ListenableWork….cancel()\n        }\n    }");
                return obj;
            }
        }
        ayoVar = new ayo(this, oeiVar);
        Object obj2 = ayoVar.a;
        oeq oeqVar2 = oeq.a;
        i = ayoVar.c;
        if (i == 0) {
        }
        ogo.d(obj2, "delegate: ListenableWork….cancel()\n        }\n    }");
        return obj2;
    }
}
