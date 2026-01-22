package defpackage;

import java.util.Arrays;
import java.util.Objects;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.DefaultExecutor;
import kotlinx.coroutines.EventLoopImplBase$DelayedTask;
/* compiled from: PG */
/* renamed from: ola  reason: default package */
/* loaded from: classes.dex */
public abstract class ola extends oky implements oko {
    private final oiz a;
    public final ojc e = new ojc(null, ojd.a);
    public final ojc f;

    public ola() {
        ojd ojdVar = ojd.a;
        this.f = new ojc(null, ojdVar);
        this.a = new oiz(false, ojdVar);
    }

    private final void y() {
        EventLoopImplBase$DelayedTask eventLoopImplBase$DelayedTask;
        okz okzVar = (okz) this.f.a;
        if (okzVar != null && !okzVar.g()) {
            long nanoTime = System.nanoTime();
            do {
                synchronized (okzVar) {
                    ory b = okzVar.b();
                    eventLoopImplBase$DelayedTask = null;
                    if (b != null) {
                        EventLoopImplBase$DelayedTask eventLoopImplBase$DelayedTask2 = (EventLoopImplBase$DelayedTask) b;
                        if (nanoTime - eventLoopImplBase$DelayedTask2.b >= 0 && z(eventLoopImplBase$DelayedTask2)) {
                            eventLoopImplBase$DelayedTask = okzVar.d(0);
                        }
                    }
                }
            } while (eventLoopImplBase$DelayedTask != null);
        }
    }

    private final boolean z(Runnable runnable) {
        while (true) {
            Object obj = this.e.a;
            if (w()) {
                return false;
            }
            if (obj == null) {
                if (this.e.d(null, runnable)) {
                    return true;
                }
            } else if (obj instanceof ork) {
                ork orkVar = (ork) obj;
                int a = orkVar.a(runnable);
                if (a == 0) {
                    return true;
                }
                if (a != 1) {
                    return false;
                }
                this.e.d(obj, orkVar.c());
            } else if (obj == olb.b) {
                return false;
            } else {
                ork orkVar2 = new ork(8, true);
                orkVar2.a((Runnable) obj);
                orkVar2.a(runnable);
                if (this.e.d(obj, orkVar2)) {
                    return true;
                }
            }
        }
    }

    @Override // defpackage.okd
    public final void a(oeo oeoVar, Runnable runnable) {
        h(runnable);
    }

    @Override // defpackage.oko
    public final void c(long j, final CancellableContinuationImpl cancellableContinuationImpl) {
        long a = olb.a(j);
        if (a < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            final long j2 = a + nanoTime;
            EventLoopImplBase$DelayedTask eventLoopImplBase$DelayedTask = new EventLoopImplBase$DelayedTask(j2, cancellableContinuationImpl) { // from class: kotlinx.coroutines.EventLoopImplBase$DelayedResumeTask
                private final CancellableContinuationImpl c;

                {
                    this.c = cancellableContinuationImpl;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.c.u(ola.this, ocn.a);
                }

                @Override // kotlinx.coroutines.EventLoopImplBase$DelayedTask
                public final String toString() {
                    String eventLoopImplBase$DelayedTask2 = super.toString();
                    CancellableContinuationImpl cancellableContinuationImpl2 = this.c;
                    Objects.toString(cancellableContinuationImpl2);
                    return eventLoopImplBase$DelayedTask2.concat(cancellableContinuationImpl2.toString());
                }
            };
            v(nanoTime, eventLoopImplBase$DelayedTask);
            ogo.s(cancellableContinuationImpl, eventLoopImplBase$DelayedTask);
        }
    }

    public oku g(long j, Runnable runnable, oeo oeoVar) {
        return okm.a.g(j, runnable, oeoVar);
    }

    public void h(Runnable runnable) {
        y();
        if (z(runnable)) {
            r();
        } else {
            DefaultExecutor.a.h(runnable);
        }
    }

    @Override // defpackage.oky
    public void j() {
        ory oryVar;
        ThreadLocal threadLocal = omh.a;
        omh.a.set(null);
        this.a.a = 1;
        boolean z = okk.a;
        while (true) {
            Object obj = this.e.a;
            if (obj == null) {
                if (this.e.d(null, olb.b)) {
                    break;
                }
            } else if (obj instanceof ork) {
                ((ork) obj).d();
                break;
            } else if (obj == olb.b) {
                break;
            } else {
                ork orkVar = new ork(8, true);
                orkVar.a((Runnable) obj);
                if (this.e.d(obj, orkVar)) {
                    break;
                }
            }
        }
        do {
        } while (k() <= 0);
        long nanoTime = System.nanoTime();
        while (true) {
            okz okzVar = (okz) this.f.a;
            if (okzVar != null) {
                synchronized (okzVar) {
                    if (okzVar.a() > 0) {
                        oryVar = okzVar.d(0);
                    } else {
                        oryVar = null;
                    }
                }
                EventLoopImplBase$DelayedTask eventLoopImplBase$DelayedTask = (EventLoopImplBase$DelayedTask) oryVar;
                if (eventLoopImplBase$DelayedTask != null) {
                    i(nanoTime, eventLoopImplBase$DelayedTask);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    @Override // defpackage.oky
    public final long k() {
        Runnable runnable;
        long j;
        EventLoopImplBase$DelayedTask eventLoopImplBase$DelayedTask;
        if (q()) {
            return 0L;
        }
        y();
        ojc ojcVar = this.e;
        while (true) {
            Object obj = ojcVar.a;
            runnable = null;
            if (obj == null) {
                break;
            } else if (obj instanceof ork) {
                ork orkVar = (ork) obj;
                Object b = orkVar.b();
                if (b != ork.a) {
                    runnable = (Runnable) b;
                    break;
                }
                this.e.d(obj, orkVar.c());
            } else if (obj == olb.b) {
                break;
            } else if (this.e.d(obj, null)) {
                runnable = (Runnable) obj;
                break;
            }
        }
        if (runnable == null) {
            ocz oczVar = this.d;
            if (oczVar == null || oczVar.isEmpty()) {
                j = Long.MAX_VALUE;
            } else {
                j = 0;
            }
            if (j == 0) {
                return 0L;
            }
            Object obj2 = this.e.a;
            if (obj2 != null) {
                if (obj2 instanceof ork) {
                    if (!((ork) obj2).e()) {
                        return 0L;
                    }
                } else {
                    if (obj2 != olb.b) {
                        return 0L;
                    }
                    return Long.MAX_VALUE;
                }
            }
            okz okzVar = (okz) this.f.a;
            if (okzVar != null && (eventLoopImplBase$DelayedTask = (EventLoopImplBase$DelayedTask) okzVar.c()) != null) {
                return ogl.k(eventLoopImplBase$DelayedTask.b - System.nanoTime(), 0L);
            }
            return Long.MAX_VALUE;
        }
        runnable.run();
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final oku u(long j, final Runnable runnable) {
        long a = olb.a(j);
        if (a < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            final long j2 = a + nanoTime;
            EventLoopImplBase$DelayedTask eventLoopImplBase$DelayedTask = new EventLoopImplBase$DelayedTask(j2, runnable) { // from class: kotlinx.coroutines.EventLoopImplBase$DelayedRunnableTask
                private final Runnable a;

                {
                    this.a = runnable;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.run();
                }

                @Override // kotlinx.coroutines.EventLoopImplBase$DelayedTask
                public final String toString() {
                    String eventLoopImplBase$DelayedTask2 = super.toString();
                    Runnable runnable2 = this.a;
                    Objects.toString(runnable2);
                    return eventLoopImplBase$DelayedTask2.concat(runnable2.toString());
                }
            };
            v(nanoTime, eventLoopImplBase$DelayedTask);
            return eventLoopImplBase$DelayedTask;
        }
        return olz.a;
    }

    public final void v(long j, EventLoopImplBase$DelayedTask eventLoopImplBase$DelayedTask) {
        if (!w()) {
            okz okzVar = (okz) this.f.a;
            EventLoopImplBase$DelayedTask eventLoopImplBase$DelayedTask2 = null;
            if (okzVar == null) {
                this.f.d(null, new okz(j));
                Object obj = this.f.a;
                ogo.b(obj);
                okzVar = (okz) obj;
            }
            synchronized (eventLoopImplBase$DelayedTask) {
                if (eventLoopImplBase$DelayedTask._heap != olb.a) {
                    synchronized (okzVar) {
                        EventLoopImplBase$DelayedTask eventLoopImplBase$DelayedTask3 = (EventLoopImplBase$DelayedTask) okzVar.b();
                        if (!w()) {
                            if (eventLoopImplBase$DelayedTask3 == null) {
                                okzVar.a = j;
                            } else {
                                long j2 = eventLoopImplBase$DelayedTask3.b;
                                if (j2 - j < 0) {
                                    j = j2;
                                }
                                long j3 = okzVar.a;
                                if (j - j3 > 0) {
                                    okzVar.a = j;
                                } else {
                                    j = j3;
                                }
                            }
                            if (eventLoopImplBase$DelayedTask.b - j < 0) {
                                eventLoopImplBase$DelayedTask.b = j;
                            }
                            boolean z = okk.a;
                            eventLoopImplBase$DelayedTask.d(okzVar);
                            ory[] oryVarArr = okzVar.b;
                            if (oryVarArr == null) {
                                oryVarArr = new ory[4];
                                okzVar.b = oryVarArr;
                            } else if (okzVar.a() >= oryVarArr.length) {
                                int a = okzVar.a();
                                Object[] copyOf = Arrays.copyOf(oryVarArr, a + a);
                                ogo.d(copyOf, "copyOf(...)");
                                oryVarArr = (ory[]) copyOf;
                                okzVar.b = oryVarArr;
                            }
                            int a2 = okzVar.a();
                            okzVar.e(a2 + 1);
                            oryVarArr[a2] = eventLoopImplBase$DelayedTask;
                            eventLoopImplBase$DelayedTask.e(a2);
                            okzVar.f(a2);
                            okz okzVar2 = (okz) this.f.a;
                            if (okzVar2 != null) {
                                eventLoopImplBase$DelayedTask2 = (EventLoopImplBase$DelayedTask) okzVar2.c();
                            }
                            if (eventLoopImplBase$DelayedTask2 == eventLoopImplBase$DelayedTask) {
                                r();
                                return;
                            }
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
        }
        i(j, eventLoopImplBase$DelayedTask);
    }

    public final boolean w() {
        return this.a.b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean x() {
        if (!p()) {
            return false;
        }
        okz okzVar = (okz) this.f.a;
        if (okzVar != null && !okzVar.g()) {
            return false;
        }
        Object obj = this.e.a;
        if (obj == null) {
            return true;
        }
        if (obj instanceof ork) {
            return ((ork) obj).e();
        }
        if (obj != olb.b) {
            return false;
        }
        return true;
    }
}
