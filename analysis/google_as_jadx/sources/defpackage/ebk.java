package defpackage;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: ebk  reason: default package */
/* loaded from: classes.dex */
public final class ebk {
    public static final ebk a;
    public static final ebk b;
    public static final ebk c;
    public static final ebk d;
    public static final ebk e;
    public static final ebk f;
    public static final ebk g;
    public static final ebk h;
    public static final ebk i;
    private static final /* synthetic */ ebk[] j;

    static {
        ebk ebkVar = new ebk("TESTONLY", 0);
        a = ebkVar;
        ebk ebkVar2 = new ebk("DEBUG", 1);
        b = ebkVar2;
        ebk ebkVar3 = new ebk("FISHFOOD", 2);
        c = ebkVar3;
        ebk ebkVar4 = new ebk("DEMOFOOD", 3);
        d = ebkVar4;
        ebk ebkVar5 = new ebk("DOGFOOD", 4);
        e = ebkVar5;
        ebk ebkVar6 = new ebk("DROIDFOOD", 5);
        f = ebkVar6;
        ebk ebkVar7 = new ebk("PLAY_RELEASE", 6);
        g = ebkVar7;
        ebk ebkVar8 = new ebk("SYSIMG_RELEASE", 7);
        h = ebkVar8;
        ebk ebkVar9 = new ebk("BETA", 8);
        i = ebkVar9;
        ebk[] ebkVarArr = {ebkVar, ebkVar2, ebkVar3, ebkVar4, ebkVar5, ebkVar6, ebkVar7, ebkVar8, ebkVar9};
        j = ebkVarArr;
        ogl.D(ebkVarArr);
    }

    private ebk(String str, int i2) {
    }

    public static ebk[] values() {
        return (ebk[]) j.clone();
    }
}
