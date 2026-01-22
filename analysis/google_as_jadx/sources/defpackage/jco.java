package defpackage;
/* compiled from: PG */
/* renamed from: jco  reason: default package */
/* loaded from: classes.dex */
public final class jco implements jbq {
    public final jfy a;
    public final ico b;

    public jco(iyx iyxVar, ico icoVar, jfy jfyVar) {
        ogo.e(iyxVar, "connectionRequest");
        ogo.e(icoVar, "stream");
        ogo.e(jfyVar, "timeSource");
        this.b = icoVar;
        this.a = jfyVar;
    }

    @Override // defpackage.jbq
    public final /* synthetic */ man a(okh okhVar, jbo jboVar) {
        ogo.e(okhVar, "scope");
        ogo.e(jboVar, "event");
        return ogy.ak(okhVar, new jbp(this, jboVar, null));
    }
}
