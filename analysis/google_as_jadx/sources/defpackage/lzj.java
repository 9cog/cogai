package defpackage;

import java.util.concurrent.Executor;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: lzj  reason: default package */
/* loaded from: classes.dex */
public final class lzj implements Executor {
    public static final lzj a;
    private static final /* synthetic */ lzj[] b;

    static {
        lzj lzjVar = new lzj();
        a = lzjVar;
        b = new lzj[]{lzjVar};
    }

    private lzj() {
    }

    public static lzj[] values() {
        return (lzj[]) b.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
