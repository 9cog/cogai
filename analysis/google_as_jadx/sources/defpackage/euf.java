package defpackage;
/* compiled from: PG */
/* renamed from: euf  reason: default package */
/* loaded from: classes.dex */
public final class euf extends ogp implements oft {
    final /* synthetic */ String a = "DELETE FROM echo_notification_event WHERE echo_notification_event_id IN (SELECT echo_notification_event_id FROM echo_notification_event ORDER BY trigger_time DESC LIMIT -1 OFFSET ?)";
    final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public euf(int i) {
        super(1);
        this.b = i;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        bdx bdxVar = (bdx) obj;
        ogo.e(bdxVar, "_connection");
        aih l = bdxVar.l(this.a);
        try {
            l.g(1, this.b);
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
