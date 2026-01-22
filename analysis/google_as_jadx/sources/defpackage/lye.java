package defpackage;

import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: lye  reason: default package */
/* loaded from: classes.dex */
final class lye {
    static final lye a = new lye();
    final Runnable b;
    final Executor c;
    lye next;

    public lye() {
        this.b = null;
        this.c = null;
    }

    public lye(Runnable runnable, Executor executor) {
        this.b = runnable;
        this.c = executor;
    }
}
