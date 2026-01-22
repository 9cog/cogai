package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: atg  reason: default package */
/* loaded from: classes.dex */
public final class atg {
    public final csx a;
    private final long b;
    private final Object c;
    private final Map d;
    private final bdx e;

    public atg(bdx bdxVar, csx csxVar) {
        long millis = TimeUnit.MINUTES.toMillis(90L);
        this.e = bdxVar;
        this.a = csxVar;
        this.b = millis;
        this.c = new Object();
        this.d = new LinkedHashMap();
    }

    public final void a(bdx bdxVar) {
        Runnable runnable;
        ogo.e(bdxVar, "token");
        synchronized (this.c) {
            runnable = (Runnable) this.d.remove(bdxVar);
        }
        if (runnable != null) {
            this.e.h(runnable);
        }
    }

    public final void b(final bdx bdxVar) {
        Runnable runnable = new Runnable() { // from class: atf
            @Override // java.lang.Runnable
            public final void run() {
                atg.this.a.C(bdxVar, 3);
            }
        };
        synchronized (this.c) {
            Runnable runnable2 = (Runnable) this.d.put(bdxVar, runnable);
        }
        this.e.i(this.b, runnable);
    }
}
