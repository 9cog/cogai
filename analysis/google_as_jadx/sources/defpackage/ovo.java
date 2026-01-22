package defpackage;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: ovo  reason: default package */
/* loaded from: classes.dex */
public final class ovo {
    public static final ovo a;
    public static final ovo b;
    public static final ovo c;
    public static final ovo d;
    public static final ovo e;
    public static final ovo f;
    public static final ovo g;
    public static final ovo h;
    public static final ovo i;
    public static final ovo j;
    public static final ovo k;
    public static final ovo l;
    public static final ovo m;
    public static final ovo n;
    private static final /* synthetic */ ovo[] p;
    public final int o;

    static {
        ovo ovoVar = new ovo("NO_ERROR", 0, 0);
        a = ovoVar;
        ovo ovoVar2 = new ovo("PROTOCOL_ERROR", 1, 1);
        b = ovoVar2;
        ovo ovoVar3 = new ovo("INTERNAL_ERROR", 2, 2);
        c = ovoVar3;
        ovo ovoVar4 = new ovo("FLOW_CONTROL_ERROR", 3, 3);
        d = ovoVar4;
        ovo ovoVar5 = new ovo("SETTINGS_TIMEOUT", 4, 4);
        e = ovoVar5;
        ovo ovoVar6 = new ovo("STREAM_CLOSED", 5, 5);
        f = ovoVar6;
        ovo ovoVar7 = new ovo("FRAME_SIZE_ERROR", 6, 6);
        g = ovoVar7;
        ovo ovoVar8 = new ovo("REFUSED_STREAM", 7, 7);
        h = ovoVar8;
        ovo ovoVar9 = new ovo("CANCEL", 8, 8);
        i = ovoVar9;
        ovo ovoVar10 = new ovo("COMPRESSION_ERROR", 9, 9);
        j = ovoVar10;
        ovo ovoVar11 = new ovo("CONNECT_ERROR", 10, 10);
        k = ovoVar11;
        ovo ovoVar12 = new ovo("ENHANCE_YOUR_CALM", 11, 11);
        l = ovoVar12;
        ovo ovoVar13 = new ovo("INADEQUATE_SECURITY", 12, 12);
        m = ovoVar13;
        ovo ovoVar14 = new ovo("HTTP_1_1_REQUIRED", 13, 13);
        n = ovoVar14;
        ovo[] ovoVarArr = {ovoVar, ovoVar2, ovoVar3, ovoVar4, ovoVar5, ovoVar6, ovoVar7, ovoVar8, ovoVar9, ovoVar10, ovoVar11, ovoVar12, ovoVar13, ovoVar14};
        p = ovoVarArr;
        ogl.D(ovoVarArr);
    }

    private ovo(String str, int i2, int i3) {
        this.o = i3;
    }

    public static ovo[] values() {
        return (ovo[]) p.clone();
    }
}
