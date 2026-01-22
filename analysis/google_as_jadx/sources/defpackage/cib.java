package defpackage;

import android.os.Process;
import java.io.Closeable;
/* compiled from: PG */
/* renamed from: cib  reason: default package */
/* loaded from: classes.dex */
public final class cib implements Closeable {
    private final int a = Process.getThreadPriority(Process.myTid());

    public cib() {
        Process.setThreadPriority(10);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Process.setThreadPriority(this.a);
    }
}
