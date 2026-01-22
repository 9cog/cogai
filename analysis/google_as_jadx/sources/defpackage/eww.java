package defpackage;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: eww  reason: default package */
/* loaded from: classes.dex */
public final class eww {
    public static final eww a;
    public static final eww b;
    public static final eww c;
    private static final /* synthetic */ eww[] e;
    public final int d;

    static {
        eww ewwVar = new eww("UNKNOWN", 0, 0);
        a = ewwVar;
        eww ewwVar2 = new eww("FOLDED", 1, 1);
        b = ewwVar2;
        eww ewwVar3 = new eww("UNFOLDED", 2, 2);
        c = ewwVar3;
        eww[] ewwVarArr = {ewwVar, ewwVar2, ewwVar3};
        e = ewwVarArr;
        ogl.D(ewwVarArr);
    }

    private eww(String str, int i, int i2) {
        this.d = i2;
    }

    public static eww[] values() {
        return (eww[]) e.clone();
    }
}
