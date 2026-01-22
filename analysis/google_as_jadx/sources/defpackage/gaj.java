package defpackage;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: gaj  reason: default package */
/* loaded from: classes.dex */
public final class gaj {
    public static final gaj a;
    public static final gaj b;
    public static final gaj c;
    private static final /* synthetic */ gaj[] e;
    public final int d;

    static {
        gaj gajVar = new gaj("TYPE_UNKNOWN", 0, 0);
        a = gajVar;
        gaj gajVar2 = new gaj("SENT_MSG", 1, 1);
        b = gajVar2;
        gaj gajVar3 = new gaj("RECEIVED_MSG", 2, 2);
        c = gajVar3;
        gaj[] gajVarArr = {gajVar, gajVar2, gajVar3};
        e = gajVarArr;
        ogl.D(gajVarArr);
    }

    private gaj(String str, int i, int i2) {
        this.d = i2;
    }

    public static gaj[] values() {
        return (gaj[]) e.clone();
    }
}
