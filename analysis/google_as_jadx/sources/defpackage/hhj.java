package defpackage;
/* compiled from: PG */
/* renamed from: hhj  reason: default package */
/* loaded from: classes.dex */
public final class hhj implements mep {
    private final hhe a;
    private final hfu b;
    private final String c = "com.google.android.as.oss";

    public hhj(hhe hheVar, hfu hfuVar) {
        this.a = hheVar;
        this.b = hfuVar;
    }

    @Override // defpackage.mep
    /* renamed from: b */
    public final hhh a() {
        hhh hhhVar = new hhh();
        hhhVar.a = this.a;
        hhhVar.b = this.b;
        hhhVar.c = this.c.equals("com.google.android.as.oss");
        return hhhVar;
    }
}
