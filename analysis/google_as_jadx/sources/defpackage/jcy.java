package defpackage;
/* compiled from: PG */
/* renamed from: jcy  reason: default package */
/* loaded from: classes.dex */
public final class jcy implements jch {
    public final jfy a;
    public final ico b;

    public jcy(iyx iyxVar, ico icoVar, jfy jfyVar) {
        ogo.e(iyxVar, "connectionRequest");
        ogo.e(icoVar, "stream");
        ogo.e(jfyVar, "timeSource");
        this.b = icoVar;
        this.a = jfyVar;
    }

    @Override // defpackage.jch
    public final /* synthetic */ man a(okh okhVar, jcf jcfVar) {
        ogo.e(okhVar, "scope");
        ogo.e(jcfVar, "event");
        return ogy.ak(okhVar, new jcg(this, jcfVar, null));
    }
}
