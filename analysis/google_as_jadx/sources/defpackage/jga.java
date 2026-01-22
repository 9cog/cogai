package defpackage;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: jga  reason: default package */
/* loaded from: classes.dex */
public final class jga {
    public static final jga a;
    public static final jga b;
    public static final jga c;
    public static final jga d;
    public static final jga e;
    public static final jga f;
    public static final jga g;
    public static final jga h;
    public static final jga i;
    public static final jga j;
    public static final jga k;
    private static final /* synthetic */ jga[] l;

    static {
        jga jgaVar = new jga("ASI_DEBUG", 0);
        a = jgaVar;
        jga jgaVar2 = new jga("ASI_FISHFOOD", 1);
        b = jgaVar2;
        jga jgaVar3 = new jga("ASI_DOGFOOD", 2);
        c = jgaVar3;
        jga jgaVar4 = new jga("ASI_DROIDFOOD", 3);
        d = jgaVar4;
        jga jgaVar5 = new jga("ASI_PROD", 4);
        e = jgaVar5;
        jga jgaVar6 = new jga("GPPS_DEBUG", 5);
        f = jgaVar6;
        jga jgaVar7 = new jga("GPPS_INTEGRATION_TEST_ONLY", 6);
        g = jgaVar7;
        jga jgaVar8 = new jga("GPPS_FISHFOOD", 7);
        h = jgaVar8;
        jga jgaVar9 = new jga("GPPS_PROD", 8);
        i = jgaVar9;
        jga jgaVar10 = new jga("PCS_INTERNAL", 9);
        j = jgaVar10;
        jga jgaVar11 = new jga("PCS_RELEASE", 10);
        k = jgaVar11;
        jga[] jgaVarArr = {jgaVar, jgaVar2, jgaVar3, jgaVar4, jgaVar5, jgaVar6, jgaVar7, jgaVar8, jgaVar9, jgaVar10, jgaVar11};
        l = jgaVarArr;
        ogl.D(jgaVarArr);
    }

    private jga(String str, int i2) {
    }

    public static jga[] values() {
        return (jga[]) l.clone();
    }
}
