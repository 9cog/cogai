package defpackage;
/* compiled from: PG */
/* renamed from: fcn  reason: default package */
/* loaded from: classes.dex */
final class fcn extends ogp implements oft {
    final /* synthetic */ String a = "DELETE FROM echo_events WHERE trigger_time <= (?) AND entity_type == (?) ";
    final /* synthetic */ long b;
    final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fcn(long j, int i) {
        super(1);
        this.b = j;
        this.c = i;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        bdx bdxVar = (bdx) obj;
        ogo.e(bdxVar, "_connection");
        aih l = bdxVar.l(this.a);
        try {
            l.g(1, this.b);
            l.g(2, this.c);
            l.m();
            l.j();
            return ocn.a;
        } catch (Throwable th) {
            l.j();
            throw th;
        }
    }
}
