package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Looper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: PG */
/* renamed from: kps  reason: default package */
/* loaded from: classes.dex */
public final class kps {
    private static volatile kps d;
    private final Context f;
    public static final bdy c = new bdy("SetupCompatServiceProvider");
    static final Intent a = new Intent().setPackage("com.google.android.setupwizard").setAction("com.google.android.setupcompat.SetupCompatService.BIND");
    final ServiceConnection b = new kpq(this);
    private volatile kpr e = new kpr(1);
    private final AtomicReference g = new AtomicReference();

    public kps(Context context) {
        this.f = context.getApplicationContext();
    }

    public static kpd b(Context context, long j, TimeUnit timeUnit) {
        knj.d(context, "Context object cannot be null.");
        kps kpsVar = d;
        if (kpsVar == null) {
            synchronized (kps.class) {
                kpsVar = d;
                if (kpsVar == null) {
                    kpsVar = new kps(context.getApplicationContext());
                    d = kpsVar;
                    d.d();
                }
            }
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            kpr c2 = kpsVar.c();
            int i = c2.a - 1;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    kpsVar.d();
                                    return kpsVar.e(j, timeUnit);
                                }
                            }
                        } else {
                            return (kpd) c2.b;
                        }
                    }
                    return kpsVar.e(j, timeUnit);
                }
                return null;
            }
            c.t("NOT_STARTED state only possible before instance is created.");
            return null;
        }
        throw new IllegalStateException("getService blocks and should not be called from the main thread.");
    }

    private final synchronized kpr c() {
        return this.e;
    }

    private final synchronized void d() {
        int i = c().a;
        if (i == 4) {
            c.q("Refusing to rebind since current state is already connected");
            return;
        }
        if (i != 1) {
            c.q("Unbinding existing service connection.");
            this.f.unbindService(this.b);
        }
        try {
            if (this.f.bindService(a, this.b, 1)) {
                if (this.e.a != 4) {
                    a(new kpr(3));
                    c.q("Context#bindService went through, now waiting for service connection");
                    return;
                }
                return;
            }
        } catch (SecurityException e) {
            c.r("Unable to bind to compat service. ".concat(e.toString()));
        }
        a(new kpr(2));
        c.r("Context#bindService did not succeed.");
    }

    private final kpd e(long j, TimeUnit timeUnit) {
        CountDownLatch countDownLatch;
        kpr c2 = c();
        if (c2.a != 4) {
            do {
                countDownLatch = (CountDownLatch) this.g.get();
                if (countDownLatch != null) {
                    break;
                }
                countDownLatch = new CountDownLatch(1);
            } while (!a.r(this.g, countDownLatch));
            bdy bdyVar = c;
            bdyVar.q("Waiting for service to get connected");
            if (countDownLatch.await(j, timeUnit)) {
                kpr c3 = c();
                bdyVar.q(String.format("Finished waiting for service to get connected. Current state = %s", kgj.y(c3.a)));
                return (kpd) c3.b;
            }
            d();
            throw new TimeoutException(String.format("Failed to acquire connection after [%s %s]", Long.valueOf(j), timeUnit));
        }
        return (kpd) c2.b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(kpr kprVar) {
        c.q(String.format("State changed: %s -> %s", kgj.y(this.e.a), kgj.y(kprVar.a)));
        this.e = kprVar;
        CountDownLatch countDownLatch = (CountDownLatch) this.g.getAndSet(null);
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }
}
