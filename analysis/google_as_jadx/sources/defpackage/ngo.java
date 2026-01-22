package defpackage;

import java.util.concurrent.Executor;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: ngo  reason: default package */
/* loaded from: classes.dex */
final class ngo implements Executor {
    public static final ngo a;
    private static final /* synthetic */ ngo[] b;

    static {
        ngo ngoVar = new ngo();
        a = ngoVar;
        b = new ngo[]{ngoVar};
    }

    private ngo() {
    }

    public static ngo[] values() {
        return (ngo[]) b.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "Context.DirectExecutor";
    }
}
