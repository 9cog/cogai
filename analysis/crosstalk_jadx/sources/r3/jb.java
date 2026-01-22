package r3;

import android.os.SystemClock;
import java.io.Closeable;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
/* loaded from: classes.dex */
public class jb implements Closeable {

    /* renamed from: l  reason: collision with root package name */
    private static final Map f14460l = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    private final String f14461e;

    /* renamed from: f  reason: collision with root package name */
    private int f14462f;

    /* renamed from: g  reason: collision with root package name */
    private double f14463g;

    /* renamed from: h  reason: collision with root package name */
    private long f14464h;

    /* renamed from: i  reason: collision with root package name */
    private long f14465i;

    /* renamed from: j  reason: collision with root package name */
    private long f14466j;

    /* renamed from: k  reason: collision with root package name */
    private long f14467k;

    private jb(String str) {
        this.f14466j = 2147483647L;
        this.f14467k = -2147483648L;
        this.f14461e = str;
    }

    private final void a() {
        this.f14462f = 0;
        this.f14463g = 0.0d;
        this.f14464h = 0L;
        this.f14466j = 2147483647L;
        this.f14467k = -2147483648L;
    }

    public static jb h(String str) {
        hb hbVar;
        jc.a();
        if (!jc.b()) {
            hbVar = hb.f14391m;
            return hbVar;
        }
        Map map = f14460l;
        if (map.get("detectorTaskWithResource#run") == null) {
            map.put("detectorTaskWithResource#run", new jb("detectorTaskWithResource#run"));
        }
        return (jb) map.get("detectorTaskWithResource#run");
    }

    public jb b() {
        this.f14464h = SystemClock.elapsedRealtimeNanos() / 1000;
        return this;
    }

    public void c(long j10) {
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        long j11 = this.f14465i;
        if (j11 != 0 && elapsedRealtimeNanos - j11 >= 1000000) {
            a();
        }
        this.f14465i = elapsedRealtimeNanos;
        this.f14462f++;
        this.f14463g += j10;
        this.f14466j = Math.min(this.f14466j, j10);
        this.f14467k = Math.max(this.f14467k, j10);
        if (this.f14462f % 50 == 0) {
            String.format(Locale.US, "[%s] cur=%dus, counts=%d, min=%dus, max=%dus, avg=%dus", this.f14461e, Long.valueOf(j10), Integer.valueOf(this.f14462f), Long.valueOf(this.f14466j), Long.valueOf(this.f14467k), Integer.valueOf((int) (this.f14463g / this.f14462f)));
            jc.a();
        }
        if (this.f14462f % 500 == 0) {
            a();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j10 = this.f14464h;
        if (j10 == 0) {
            throw new IllegalStateException("Did you forget to call start()?");
        }
        g(j10);
    }

    public void g(long j10) {
        c((SystemClock.elapsedRealtimeNanos() / 1000) - j10);
    }
}
