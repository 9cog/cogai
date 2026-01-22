package defpackage;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: gbl  reason: default package */
/* loaded from: classes.dex */
public final class gbl {
    public static final gbl a;
    public static final gbl b;
    public static final gbl c;
    public static final gbl d;
    public static final gbl e;
    private static final /* synthetic */ gbl[] f;

    static {
        gbl gblVar = new gbl("CONTACT_ID", 0);
        a = gblVar;
        gbl gblVar2 = new gbl("SHORTCUT_ID", 1);
        b = gblVar2;
        gbl gblVar3 = new gbl("EMAIL_ADDRESS", 2);
        c = gblVar3;
        gbl gblVar4 = new gbl("PHONE_NUMBER", 3);
        d = gblVar4;
        gbl gblVar5 = new gbl("NAME", 4);
        e = gblVar5;
        gbl[] gblVarArr = {gblVar, gblVar2, gblVar3, gblVar4, gblVar5};
        f = gblVarArr;
        ogl.D(gblVarArr);
    }

    private gbl(String str, int i) {
    }

    public static gbl[] values() {
        return (gbl[]) f.clone();
    }
}
