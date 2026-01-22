package defpackage;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: fje  reason: default package */
/* loaded from: classes.dex */
public final class fje {
    public static final fje a;
    public static final fje b;
    public static final fje c;
    private static final /* synthetic */ fje[] d;

    static {
        fje fjeVar = new fje("ECHO", 0);
        a = fjeVar;
        fje fjeVar2 = new fje("AGSA", 1);
        b = fjeVar2;
        fje fjeVar3 = new fje("GMS_CORE", 2);
        c = fjeVar3;
        fje[] fjeVarArr = {fjeVar, fjeVar2, fjeVar3};
        d = fjeVarArr;
        ogl.D(fjeVarArr);
    }

    private fje(String str, int i) {
    }

    public static fje[] values() {
        return (fje[]) d.clone();
    }
}
