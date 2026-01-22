package defpackage;
/* compiled from: PG */
/* renamed from: ble  reason: default package */
/* loaded from: classes.dex */
final class ble extends ogp implements oft {
    final /* synthetic */ String a = "DELETE FROM action_invocations WHERE last_invoke_time_in_millis >= ? AND last_invoke_time_in_millis < ?";
    final /* synthetic */ long b;
    final /* synthetic */ long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ble(long j, long j2) {
        super(1);
        this.b = j;
        this.c = j2;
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
