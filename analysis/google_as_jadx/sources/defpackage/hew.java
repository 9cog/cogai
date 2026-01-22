package defpackage;
/* compiled from: PG */
/* renamed from: hew  reason: default package */
/* loaded from: classes.dex */
public final class hew extends hdv {
    static final hee a = new hee("PcsGrpc__idle_timeout_seconds", 60);
    public final hei b;

    public hew(hei heiVar) {
        this.b = heiVar;
    }

    @Override // defpackage.hdv
    public final /* synthetic */ Object a() {
        het hetVar = new het();
        hetVar.a(1800);
        hetVar.a(hfc.e(this.b, a).intValue());
        if (hetVar.b == 1) {
            return new heu(hetVar.a);
        }
        throw new IllegalStateException("Missing required properties: idleTimeoutSeconds");
    }
}
