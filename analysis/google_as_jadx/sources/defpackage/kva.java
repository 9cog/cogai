package defpackage;

import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: kva  reason: default package */
/* loaded from: classes.dex */
public final class kva implements Runnable {
    public lzb a;
    public Executor b;

    public kva(lzb lzbVar, Executor executor) {
        this.a = lzbVar;
        hgz.at(executor);
        this.b = executor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a = null;
        this.b = null;
    }
}
