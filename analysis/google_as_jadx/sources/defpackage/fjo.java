package defpackage;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: fjo  reason: default package */
/* loaded from: classes.dex */
public final class fjo {
    public static final fjo a;
    public static final fjo b;
    public static final fjo c;
    private static final /* synthetic */ fjo[] d;

    static {
        fjo fjoVar = new fjo("WEIGHTED", 0);
        a = fjoVar;
        fjo fjoVar2 = new fjo("PROB_OR", 1);
        b = fjoVar2;
        fjo fjoVar3 = new fjo("SORT", 2);
        c = fjoVar3;
        fjo[] fjoVarArr = {fjoVar, fjoVar2, fjoVar3};
        d = fjoVarArr;
        ogl.D(fjoVarArr);
    }

    private fjo(String str, int i) {
    }

    public static fjo[] values() {
        return (fjo[]) d.clone();
    }
}
