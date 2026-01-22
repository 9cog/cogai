package defpackage;

import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: cwj  reason: default package */
/* loaded from: classes.dex */
public final class cwj {
    public static final lph a = flc.a;
    public final cji b;
    public cud d;
    public final cwh e;
    public final chx j;
    private final mar l;
    private final AtomicBoolean m = new AtomicBoolean(true);
    public final Object c = new Object();
    public volatile boolean f = false;
    public volatile boolean g = true;
    public final chx h = new chx(60);
    public final chx i = new chx(5);
    public Locale k = Locale.US;

    public cwj(cji cjiVar, mar marVar) {
        this.b = cjiVar;
        this.l = marVar;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(true);
        AtomicReference atomicReference = new AtomicReference(null);
        AtomicReference atomicReference2 = new AtomicReference(null);
        cwi cwiVar = cwi.ASR;
        if (cwiVar != null) {
            int k = cjiVar.k();
            TimeUnit timeUnit = TimeUnit.MINUTES;
            if (timeUnit != null) {
                this.e = new cwh(cwiVar, atomicReference, atomicBoolean, k, timeUnit, atomicReference2, atomicBoolean2);
                this.j = new chx(cjiVar.j());
                return;
            }
            throw new NullPointerException("Null timeoutIntervalUnit");
        }
        throw new NullPointerException("Null controllerType");
    }

    private final void e(cwh cwhVar) {
        if (cwhVar.a == cwi.ASR) {
            this.f = false;
        }
        map mapVar = (map) cwhVar.f.getAndSet(null);
        if (mapVar != null) {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsModelsStateMachine", "cancelRestart", 301, "CaptionsModelsStateMachine.java")).v("Canceling scheduled %s restart", cwhVar.a);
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

    private final void h(final cwh cwhVar) {
        final int i = cwhVar.d;
        if (i > 0) {
            e(cwhVar);
            final TimeUnit timeUnit = cwhVar.e;
            final cwi cwiVar = cwhVar.a;
            cwhVar.f.set(this.l.d(new Runnable() { // from class: cwg
                @Override // java.lang.Runnable
                public final void run() {
                    cwi cwiVar2 = cwiVar;
                    cwj cwjVar = cwj.this;
                    if (cwiVar2 == cwi.ASR && !cwjVar.g) {
                        cwjVar.f = true;
                        return;
                    }
                    cwh cwhVar2 = cwhVar;
                    TimeUnit timeUnit2 = timeUnit;
                    ((lpe) ((lpe) cwj.a.f()).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsModelsStateMachine", "scheduleRestart", 270, "CaptionsModelsStateMachine.java")).K("Forcing %s restart (%d %s passed)", cwiVar2, Integer.valueOf(i), timeUnit2.toString().toLowerCase(Locale.US));
                    cwjVar.d(cwhVar2);
                }
            }, i, timeUnit));
            if (!cwhVar.g.get()) {
                e(cwhVar);
            }
        }
    }

    public final void a() {
        e(this.e);
    }

    public final void b() {
        this.j.d();
        synchronized (this.c) {
            if (this.e.b.get() != null && this.e.c.getAndSet(false)) {
                if (!this.m.getAndSet(true)) {
                    g(this.d, this.k);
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
                g((cud) this.e.b.get(), this.k);
                h(this.e);
            }
        }
    }

    public final void d(cwh cwhVar) {
        synchronized (this.c) {
            cwi cwiVar = cwhVar.a;
            if (cwiVar == cwi.ASR) {
                this.f = false;
            }
            cud cudVar = (cud) cwhVar.b.get();
            AtomicBoolean atomicBoolean = cwhVar.c;
            if (cudVar != null && atomicBoolean.get()) {
                f(cudVar);
                g(cudVar, this.k);
                h(cwhVar);
                return;
            }
            ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsModelsStateMachine", "restartIfLoaded", 322, "CaptionsModelsStateMachine.java")).v("restartIfLoaded(): %s not loaded, no need to restart", cwiVar);
        }
    }
}
