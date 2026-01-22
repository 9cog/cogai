package defpackage;

import android.os.Process;
import java.util.concurrent.ThreadFactory;
/* compiled from: PG */
/* renamed from: hsq  reason: default package */
/* loaded from: classes.dex */
public final class hsq implements ThreadFactory {
    private final ThreadFactory a;

    public hsq(ThreadFactory threadFactory) {
        this.a = threadFactory;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(final Runnable runnable) {
        return this.a.newThread(new Runnable() { // from class: hsp
            @Override // java.lang.Runnable
            public final void run() {
                Process.myTid();
                runnable.run();
            }
        });
    }
}
