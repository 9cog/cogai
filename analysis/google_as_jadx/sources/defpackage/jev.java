package defpackage;
/* compiled from: PG */
/* renamed from: jev  reason: default package */
/* loaded from: classes.dex */
final class jev extends ogp implements oft {
    final /* synthetic */ String a = "DELETE FROM blobs";

    public jev() {
        super(1);
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        bdx bdxVar = (bdx) obj;
        ogo.e(bdxVar, "_connection");
        aih l = bdxVar.l(this.a);
        try {
            l.m();
            int R = wn.R(bdxVar);
            l.j();
            return Integer.valueOf(R);
        } catch (Throwable th) {
            l.j();
            throw th;
        }
    }
}
