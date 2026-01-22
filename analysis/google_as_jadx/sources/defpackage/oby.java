package defpackage;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: oby  reason: default package */
/* loaded from: classes.dex */
public final class oby {
    public static final oby a;
    public static final oby b;
    public static final oby c;
    private static final /* synthetic */ oby[] d;

    static {
        oby obyVar = new oby("SYNCHRONIZED", 0);
        a = obyVar;
        oby obyVar2 = new oby("PUBLICATION", 1);
        b = obyVar2;
        oby obyVar3 = new oby("NONE", 2);
        c = obyVar3;
        oby[] obyVarArr = {obyVar, obyVar2, obyVar3};
        d = obyVarArr;
        ogl.D(obyVarArr);
    }

    private oby(String str, int i) {
    }

    public static oby[] values() {
        return (oby[]) d.clone();
    }
}
