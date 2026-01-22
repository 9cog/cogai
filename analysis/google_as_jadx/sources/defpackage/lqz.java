package defpackage;

import android.os.Build;
import android.util.Log;
import j$.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
/* compiled from: PG */
/* renamed from: lqz  reason: default package */
/* loaded from: classes.dex */
public final class lqz extends lqq {
    static final boolean a;
    static final boolean b;
    static final boolean c;
    public static final AtomicReference d;
    private static final AtomicLong e;
    private static final ConcurrentLinkedQueue f;
    private volatile lpp g;

    static {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (Build.FINGERPRINT != null && !"robolectric".equals(Build.FINGERPRINT)) {
            z = false;
        } else {
            z = true;
        }
        a = z;
        if (!"goldfish".equals(Build.HARDWARE) && !"ranchu".equals(Build.HARDWARE)) {
            z2 = false;
        } else {
            z2 = true;
        }
        b = z2;
        if ("eng".equals(Build.TYPE) || "userdebug".equals(Build.TYPE)) {
            z3 = true;
        }
        c = z3;
        d = new AtomicReference();
        e = new AtomicLong();
        f = new ConcurrentLinkedQueue();
    }

    public lqz(String str) {
        super(str);
        if (!a && !b) {
            if (c) {
                this.g = lrd.c.b(false).a(d());
                return;
            } else {
                this.g = null;
                return;
            }
        }
        this.g = new lqr().a(d());
    }

    public static void c() {
        while (true) {
            lqz lqzVar = (lqz) lqy.a.poll();
            if (lqzVar != null) {
                lqzVar.g = ((lqs) d.get()).a(lqzVar.d());
            } else {
                f();
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, lpo] */
    private static void f() {
        while (true) {
            par parVar = (par) f.poll();
            if (parVar != null) {
                e.getAndDecrement();
                ?? r1 = parVar.b;
                Object obj = parVar.a;
                if (!r1.T()) {
                    if (((lpp) obj).b(r1.o())) {
                    }
                }
                ((lpp) obj).a(r1);
            } else {
                return;
            }
        }
    }

    @Override // defpackage.lpp
    public final void a(lpo lpoVar) {
        if (this.g != null) {
            this.g.a(lpoVar);
            return;
        }
        if (e.incrementAndGet() > 20) {
            f.poll();
            Log.w("ProxyAndroidLoggerBackend", "Too many Flogger logs received before configuration. Dropping old logs.");
        }
        f.offer(new par(this, lpoVar));
        if (this.g != null) {
            f();
        }
    }

    @Override // defpackage.lpp
    public final boolean b(Level level) {
        if (this.g != null && !this.g.b(level)) {
            return false;
        }
        return true;
    }

    @Override // defpackage.lqq, defpackage.lpp
    public final void e(RuntimeException runtimeException, lpo lpoVar) {
        if (this.g != null) {
            this.g.e(runtimeException, lpoVar);
        } else {
            Log.e("ProxyAndroidLoggerBackend", "Internal logging error before configuration", runtimeException);
        }
    }
}
