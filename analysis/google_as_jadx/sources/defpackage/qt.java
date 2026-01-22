package defpackage;

import java.util.concurrent.Executor;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: qt  reason: default package */
/* loaded from: classes.dex */
public final class qt implements Executor {
    public static final qt a;
    private static final /* synthetic */ qt[] b;

    static {
        qt qtVar = new qt();
        a = qtVar;
        b = new qt[]{qtVar};
    }

    private qt() {
    }

    public static qt[] values() {
        return (qt[]) b.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}
