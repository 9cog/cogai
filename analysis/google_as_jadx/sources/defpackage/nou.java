package defpackage;

import java.util.Locale;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
/* compiled from: PG */
/* renamed from: nou  reason: default package */
/* loaded from: classes.dex */
final class nou implements Runnable, ngn {
    public final boolean a;
    public final boolean b;
    public final long c;
    public volatile ScheduledFuture d;
    public volatile boolean e;
    final /* synthetic */ npa f;

    public nou(npa npaVar, ngu nguVar, boolean z) {
        long b;
        this.f = npaVar;
        this.a = z;
        if (nguVar == null) {
            this.b = false;
            b = 0;
        } else {
            this.b = true;
            b = nguVar.b(TimeUnit.NANOSECONDS);
        }
        this.c = b;
    }

    @Override // defpackage.ngn
    public final void a(ngt ngtVar) {
        if (this.b && this.a && (ngtVar.c() instanceof TimeoutException)) {
            this.f.h.c(b());
        } else {
            this.f.h.c(ogl.R(ngtVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final nkf b() {
        String str;
        double longValue;
        long abs = Math.abs(this.c) / TimeUnit.SECONDS.toNanos(1L);
        long abs2 = Math.abs(this.c) % TimeUnit.SECONDS.toNanos(1L);
        StringBuilder sb = new StringBuilder();
        if (true != this.a) {
            str = "CallOptions";
        } else {
            str = "Context";
        }
        sb.append(str);
        sb.append(" deadline exceeded after ");
        if (this.c < 0) {
            sb.append('-');
        }
        sb.append(abs);
        sb.append(String.format(Locale.US, ".%09d", Long.valueOf(abs2)));
        sb.append("s. ");
        Long l = (Long) this.f.g.e(ngc.a);
        Locale locale = Locale.US;
        if (l == null) {
            longValue = 0.0d;
        } else {
            longValue = l.longValue() / npa.a;
        }
        sb.append(String.format(locale, "Name resolution delay %.9f seconds.", Double.valueOf(longValue)));
        if (this.f.h != null) {
            nrp nrpVar = new nrp();
            this.f.h.b(nrpVar);
            sb.append(" ");
            sb.append(nrpVar);
        }
        return nkf.e.f(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void c() {
        this.e = true;
        ScheduledFuture scheduledFuture = this.d;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f.e.g(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f.h.c(b());
    }
}
