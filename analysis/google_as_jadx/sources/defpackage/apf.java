package defpackage;

import java.util.concurrent.Executor;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: apf  reason: default package */
/* loaded from: classes.dex */
public final class apf implements Executor {
    public static final apf a;
    private static final /* synthetic */ apf[] b;

    static {
        apf apfVar = new apf();
        a = apfVar;
        b = new apf[]{apfVar};
    }

    private apf() {
    }

    public static apf[] values() {
        return (apf[]) b.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        ogo.e(runnable, "command");
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}
