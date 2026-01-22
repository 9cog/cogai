package defpackage;

import android.os.Process;
import android.os.StrictMode;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: PG */
/* renamed from: hst  reason: default package */
/* loaded from: classes.dex */
public final class hst implements hss {
    private final Map b = new ConcurrentHashMap();
    private final hsm c;
    private final AtomicInteger d;
    private final AtomicInteger e;
    private volatile hsk f;

    public hst(hsm hsmVar) {
        new ConcurrentHashMap();
        this.d = new AtomicInteger();
        this.e = new AtomicInteger();
        this.c = hsmVar;
        this.f = hsk.a;
    }

    @Override // defpackage.hss
    public final void a() {
        this.e.getAndIncrement();
    }

    @Override // defpackage.hss
    public final void b() {
        this.d.getAndIncrement();
    }

    @Override // defpackage.hss
    public final void c(long j) {
        hsl hslVar = (hsl) this.b.remove(Long.valueOf(j));
        if (hslVar != null) {
            int i = hslVar.a;
            StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
            try {
                hsk a = hsj.a(new File(String.format(Locale.US, "/proc/self/task/%d/schedstat", Integer.valueOf(i))));
                StrictMode.setThreadPolicy(allowThreadDiskReads);
                if (a != hsk.a) {
                    hsk hskVar = this.f;
                    this.f = new hsk(hskVar.b + a.b, hskVar.c + a.c, hskVar.d + a.d);
                }
            } catch (Throwable th) {
                StrictMode.setThreadPolicy(allowThreadDiskReads);
                throw th;
            }
        }
    }

    @Override // defpackage.hss
    public final void d(long j) {
        Map map = this.b;
        Long valueOf = Long.valueOf(j);
        if (map.containsKey(valueOf)) {
            return;
        }
        this.b.put(valueOf, new hsl(Process.myTid(), j, Thread.currentThread().getName(), this.c.a));
    }
}
