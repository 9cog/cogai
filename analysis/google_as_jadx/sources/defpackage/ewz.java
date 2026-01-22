package defpackage;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: ewz  reason: default package */
/* loaded from: classes.dex */
public final class ewz {
    public static final ewz a;
    public static final ewz b;
    public static final ewz c;
    private static final /* synthetic */ ewz[] e;
    public final int d;

    static {
        ewz ewzVar = new ewz("TYPE_UNKNOWN", 0, 0);
        a = ewzVar;
        ewz ewzVar2 = new ewz("TYPE_DIRECT_SHARE", 1, 1);
        b = ewzVar2;
        ewz ewzVar3 = new ewz("TYPE_APP_SHARE", 2, 2);
        c = ewzVar3;
        ewz[] ewzVarArr = {ewzVar, ewzVar2, ewzVar3};
        e = ewzVarArr;
        ogl.D(ewzVarArr);
    }

    private ewz(String str, int i, int i2) {
        this.d = i2;
    }

    public static ewz[] values() {
        return (ewz[]) e.clone();
    }
}
