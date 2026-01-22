package defpackage;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: ebl  reason: default package */
/* loaded from: classes.dex */
public final class ebl {
    public static final ebl a;
    public static final ebl b;
    public static final ebl c;
    public static final ebl d;
    public static final ebl e;
    public static final ebl f;
    public static final ebl g;
    private static final /* synthetic */ ebl[] i;
    public final int h;

    static {
        ebl eblVar = new ebl("Q", 0, 29);
        a = eblVar;
        ebl eblVar2 = new ebl("R", 1, 30);
        b = eblVar2;
        ebl eblVar3 = new ebl("S", 2, 31);
        c = eblVar3;
        ebl eblVar4 = new ebl("T", 3, 33);
        d = eblVar4;
        ebl eblVar5 = new ebl("U", 4, 34);
        e = eblVar5;
        ebl eblVar6 = new ebl("V", 5, 35);
        f = eblVar6;
        ebl eblVar7 = new ebl("B", 6, 36);
        g = eblVar7;
        ebl[] eblVarArr = {eblVar, eblVar2, eblVar3, eblVar4, eblVar5, eblVar6, eblVar7};
        i = eblVarArr;
        ogl.D(eblVarArr);
    }

    private ebl(String str, int i2, int i3) {
        this.h = i3;
    }

    public static ebl[] values() {
        return (ebl[]) i.clone();
    }
}
