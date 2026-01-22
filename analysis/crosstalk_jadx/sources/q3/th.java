package q3;

import android.content.Context;
import android.os.SystemClock;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
/* loaded from: classes.dex */
public final class th {

    /* renamed from: a  reason: collision with root package name */
    private final b3.w f13688a;

    /* renamed from: b  reason: collision with root package name */
    private final AtomicLong f13689b = new AtomicLong(-1);

    th(Context context, String str) {
        this.f13688a = b3.v.b(context, b3.x.c().b("mlkit:vision").a());
    }

    public static th a(Context context) {
        return new th(context, "mlkit:vision");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(long j10, Exception exc) {
        this.f13689b.set(j10);
    }

    public final synchronized void c(int i10, int i11, long j10, long j11) {
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f13689b.get() != -1 && elapsedRealtime - this.f13689b.get() <= TimeUnit.MINUTES.toMillis(30L)) {
            return;
        }
        this.f13688a.a(new b3.u(0, Arrays.asList(new b3.p(i10, i11, 0, j10, j11, null, null, 0)))).e(new w3.g() { // from class: q3.sh
            @Override // w3.g
            public final void d(Exception exc) {
                th.this.b(elapsedRealtime, exc);
            }
        });
    }
}
