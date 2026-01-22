package defpackage;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: otn  reason: default package */
/* loaded from: classes.dex */
public final class otn {
    public static final otn a;
    public static final otn b;
    public static final otn c;
    public static final otn d;
    public static final otn e;
    public static final otn f;
    private static final /* synthetic */ otn[] h;
    public final String g;

    static {
        otn otnVar = new otn("HTTP_1_0", 0, "http/1.0");
        a = otnVar;
        otn otnVar2 = new otn("HTTP_1_1", 1, "http/1.1");
        b = otnVar2;
        otn otnVar3 = new otn("SPDY_3", 2, "spdy/3.1");
        c = otnVar3;
        otn otnVar4 = new otn("HTTP_2", 3, "h2");
        d = otnVar4;
        otn otnVar5 = new otn("H2_PRIOR_KNOWLEDGE", 4, "h2_prior_knowledge");
        e = otnVar5;
        otn otnVar6 = new otn("QUIC", 5, "quic");
        f = otnVar6;
        otn[] otnVarArr = {otnVar, otnVar2, otnVar3, otnVar4, otnVar5, otnVar6};
        h = otnVarArr;
        ogl.D(otnVarArr);
    }

    private otn(String str, int i, String str2) {
        this.g = str2;
    }

    public static otn[] values() {
        return (otn[]) h.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.g;
    }
}
