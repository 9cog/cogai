package defpackage;

import java.util.concurrent.ThreadFactory;
/* compiled from: PG */
/* renamed from: hsv  reason: default package */
/* loaded from: classes.dex */
public final class hsv implements ThreadFactory {
    public final hss a;
    private final ThreadFactory b;

    public hsv(ThreadFactory threadFactory, hss hssVar) {
        this.b = threadFactory;
        this.a = hssVar;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(final Runnable runnable) {
        return this.b.newThread(new Runnable() { // from class: hsu
            @Override // java.lang.Runnable
            public final void run() {
                long id = Thread.currentThread().getId();
                hsv hsvVar = hsv.this;
                hsvVar.a.d(id);
                try {
                    runnable.run();
                } finally {
                    hsvVar.a.c(id);
                }
            }
        });
    }
}
