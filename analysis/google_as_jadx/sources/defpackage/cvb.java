package defpackage;

import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: cvb  reason: default package */
/* loaded from: classes.dex */
public final class cvb {
    public static final lph a = flc.a;
    public final cji b;
    public cud d;
    public final cuz e;
    public final chx i;
    private final mar k;
    private final AtomicBoolean l = new AtomicBoolean(true);
    public final Object c = new Object();
    public volatile boolean f = false;
    public volatile boolean g = true;
    public final chx h = new chx(30);
    public Locale j = Locale.US;

    public cvb(cji cjiVar, mar marVar) {
        this.b = cjiVar;
        this.k = marVar;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(true);
        AtomicReference atomicReference = new AtomicReference(null);
        AtomicReference atomicReference2 = new AtomicReference(null);
        cva cvaVar = cva.ASR;
        if (cvaVar != null) {
            int k = cjiVar.k();
            TimeUnit timeUnit = TimeUnit.MINUTES;
            if (timeUnit != null) {
                this.e = new cuz(cvaVar, atomicReference, atomicBoolean, k, timeUnit, atomicReference2, atomicBoolean2);
                this.i = new chx(cjiVar.j());
                return;
            }
            throw new NullPointerException("Null timeoutIntervalUnit");
        }
        throw new NullPointerException("Null controllerType");
    }

    private final void e(cuz cuzVar) {
        if (cuzVar.a == cva.ASR) {
            this.f = false;
        }
        map mapVar = (map) cuzVar.f.getAndSet(null);
        if (mapVar != null) {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsModelsStateMachine", "cancelRestart", 293, "CaptionsModelsStateMachine.java")).v("Canceling scheduled %s restart", cuzVar.a);
            mapVar.cancel(false);
        }
    }

    private static void f(cud cudVar) {
        if (cudVar != null) {
            cudVar.a();
        }
    }

    private static void g(cud cudVar, Locale locale) {
        if (cudVar != null) {
            cudVar.b(locale);
        }
    }

    private final void h(final cuz cuzVar) {
        final int i = cuzVar.d;
        if (i > 0) {
            e(cuzVar);
            final TimeUnit timeUnit = cuzVar.e;
            final cva cvaVar = cuzVar.a;
            cuzVar.f.set(this.k.d(new Runnable() { // from class: cuy
                @Override // java.lang.Runnable
                public final void run() {
                    cva cvaVar2 = cvaVar;
                    cvb cvbVar = cvb.this;
                    if (cvaVar2 == cva.ASR && !cvbVar.g) {
                        cvbVar.f = true;
                        return;
                    }
                    cuz cuzVar2 = cuzVar;
                    TimeUnit timeUnit2 = timeUnit;
                    ((lpe) ((lpe) cvb.a.f()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsModelsStateMachine", "scheduleRestart", 262, "CaptionsModelsStateMachine.java")).K("Forcing %s restart (%d %s passed)", cvaVar2, Integer.valueOf(i), timeUnit2.toString().toLowerCase(Locale.US));
                    cvbVar.d(cuzVar2);
                }
            }, i, timeUnit));
            if (!cuzVar.g.get()) {
                e(cuzVar);
            }
        }
    }

    public final void a() {
        e(this.e);
    }

    public final void b() {
        this.i.d();
        synchronized (this.c) {
            if (this.e.b.get() != null && this.e.c.getAndSet(false)) {
                if (!this.l.getAndSet(true)) {
                    g(this.d, this.j);
                }
                a();
                f((cud) this.e.b.get());
            }
        }
        this.g = true;
    }

    public final void c() {
        synchronized (this.c) {
            if (this.e.b.get() != null && !this.e.c.getAndSet(true)) {
                g((cud) this.e.b.get(), this.j);
                h(this.e);
            }
        }
    }

    public final void d(cuz cuzVar) {
        synchronized (this.c) {
            cva cvaVar = cuzVar.a;
            if (cvaVar == cva.ASR) {
                this.f = false;
            }
            cud cudVar = (cud) cuzVar.b.get();
            AtomicBoolean atomicBoolean = cuzVar.c;
            if (cudVar != null && atomicBoolean.get()) {
                f(cudVar);
                g(cudVar, this.j);
                h(cuzVar);
                return;
            }
            ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsModelsStateMachine", "restartIfLoaded", 314, "CaptionsModelsStateMachine.java")).v("restartIfLoaded(): %s not loaded, no need to restart", cvaVar);
        }
    }
}
