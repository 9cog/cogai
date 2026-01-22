package defpackage;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: lxu  reason: default package */
/* loaded from: classes.dex */
public final class lxu {
    public static final lxu a;
    private static final /* synthetic */ lxu[] b;

    static {
        lxu lxuVar = new lxu();
        a = lxuVar;
        b = new lxu[]{lxuVar};
    }

    private lxu() {
    }

    public static lxu[] values() {
        return (lxu[]) b.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "TimeSource.system()";
    }
}
