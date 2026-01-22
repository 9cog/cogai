package defpackage;

import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: qi  reason: default package */
/* loaded from: classes.dex */
final class qi {
    static final qi a = new qi(null, null);
    final Runnable b;
    final Executor c;
    qi next;

    public qi(Runnable runnable, Executor executor) {
        this.b = runnable;
        this.c = executor;
    }
}
