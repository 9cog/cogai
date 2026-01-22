package defpackage;
/* compiled from: PG */
/* renamed from: bln  reason: default package */
/* loaded from: classes.dex */
final class bln extends ogp implements oft {
    final /* synthetic */ String a = "DELETE FROM action_invocation_meta";

    public bln() {
        super(1);
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        bdx bdxVar = (bdx) obj;
        ogo.e(bdxVar, "_connection");
        aih l = bdxVar.l(this.a);
        try {
            l.m();
            l.j();
            return ocn.a;
        } catch (Throwable th) {
            l.j();
            throw th;
        }
    }
}
