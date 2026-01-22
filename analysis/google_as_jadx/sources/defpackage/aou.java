package defpackage;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: PG */
/* renamed from: aou  reason: default package */
/* loaded from: classes.dex */
public final class aou implements ThreadFactory {
    final /* synthetic */ boolean a;
    private final AtomicInteger b = new AtomicInteger(0);

    public aou(boolean z) {
        this.a = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        String str;
        ogo.e(runnable, "runnable");
        StringBuilder sb = new StringBuilder();
        if (true != this.a) {
            str = "androidx.work-";
        } else {
            str = "WM.task-";
        }
        sb.append(str);
        sb.append(this.b.incrementAndGet());
        return new Thread(runnable, sb.toString());
    }
}
