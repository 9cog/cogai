package defpackage;

import java.util.concurrent.Future;
/* compiled from: PG */
/* renamed from: mad  reason: default package */
/* loaded from: classes.dex */
public final class mad implements Runnable {
    man a;
    Future b;

    public mad(man manVar, Future future) {
        this.a = manVar;
        this.b = future;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mgb.R(this.a, this.b);
        this.a = null;
        this.b = null;
    }
}
