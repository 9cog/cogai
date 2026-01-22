package defpackage;

import android.os.Trace;
import j$.lang.Iterable$EL;
import j$.util.function.Consumer$CC;
import java.util.ArrayDeque;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: kvr  reason: default package */
/* loaded from: classes.dex */
public final class kvr {
    public static final ThreadLocal b;
    private static final lhz c = lhz.M("android.support.v4.app.FragmentViewLifecycleOwner.handleLifecycleEvent", "com.google.android.libraries.logging.logger.transmitters.clearcut", "com.google.android.libraries.performance.primes.transmitter.clearcut", "com.google.android.libraries.performance.primes.metrics.crash.CrashMetricServiceImpl", "com.google.android.libraries.performance.primes.metrics.crash.applicationexit.ApplicationExitMetricServiceImpl");
    private static final AtomicReference d = new AtomicReference(lmi.a);
    public static final WeakHashMap a = new WeakHashMap();

    static {
        new kvq();
        b = new kvm();
        new ArrayDeque();
        new ArrayDeque();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [kwl, java.lang.Object] */
    public static kwl a() {
        return e().c;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [kwl, java.lang.Object] */
    public static kwl b() {
        nvp e = e();
        ?? r1 = e.c;
        if (r1 != 0) {
            return r1;
        }
        kvh kvhVar = kvu.a;
        UUID b2 = kvs.a.b();
        lhz c2 = c();
        if (!c2.isEmpty()) {
            Iterable$EL.forEach(c2, new Consumer() { // from class: kvt
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    kvh kvhVar2 = kvu.a;
                    ((kwo) obj).a();
                }

                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
        }
        return new kvu(b2, kvu.a, e);
    }

    public static lhz c() {
        return (lhz) d.get();
    }

    public static void d(kwl kwlVar) {
        f(e(), kwlVar);
    }

    public static nvp e() {
        return (nvp) b.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [kwl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    public static kwl f(nvp nvpVar, kwl kwlVar) {
        kwl kwlVar2;
        Object obj = nvpVar.a;
        ?? r0 = nvpVar.c;
        if (r0 != kwlVar) {
            if (r0 == 0) {
                nvpVar.b = kvn.a();
            }
            Object obj2 = nvpVar.a;
            if (nvpVar.b) {
                if (r0 != 0) {
                    if (kwlVar != null) {
                        if (r0.a() == kwlVar && !knj.J(r0)) {
                            Trace.endSection();
                        } else if (r0 == kwlVar.a() && !knj.J(kwlVar)) {
                            knj.G(kwlVar);
                        } else {
                            kwlVar2 = kwlVar;
                        }
                    } else {
                        kwlVar2 = null;
                    }
                    knj.I(r0);
                } else {
                    kwlVar2 = kwlVar;
                }
                if (kwlVar2 != null) {
                    knj.H(kwlVar2);
                }
            }
            if (r0 != kwlVar) {
                if (kwlVar == null) {
                    kwlVar = null;
                }
                if (r0 == 0) {
                    r0 = 0;
                }
                nvpVar.c = kwlVar;
                return r0;
            }
            return kwlVar;
        }
        return kwlVar;
    }
}
