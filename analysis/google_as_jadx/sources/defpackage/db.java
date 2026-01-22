package defpackage;

import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: db  reason: default package */
/* loaded from: classes.dex */
final class db implements Executor {
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        new Thread(runnable).start();
    }
}
