package defpackage;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: otw  reason: default package */
/* loaded from: classes.dex */
public final class otw {
    public static final otw a;
    public static final otw b;
    public static final otw c;
    public static final otw d;
    public static final otw e;
    private static final /* synthetic */ otw[] g;
    public final String f;

    static {
        otw otwVar = new otw("TLS_1_3", 0, "TLSv1.3");
        a = otwVar;
        otw otwVar2 = new otw("TLS_1_2", 1, "TLSv1.2");
        b = otwVar2;
        otw otwVar3 = new otw("TLS_1_1", 2, "TLSv1.1");
        c = otwVar3;
        otw otwVar4 = new otw("TLS_1_0", 3, "TLSv1");
        d = otwVar4;
        otw otwVar5 = new otw("SSL_3_0", 4, "SSLv3");
        e = otwVar5;
        otw[] otwVarArr = {otwVar, otwVar2, otwVar3, otwVar4, otwVar5};
        g = otwVarArr;
        ogl.D(otwVarArr);
    }

    private otw(String str, int i, String str2) {
        this.f = str2;
    }

    public static otw[] values() {
        return (otw[]) g.clone();
    }
}
