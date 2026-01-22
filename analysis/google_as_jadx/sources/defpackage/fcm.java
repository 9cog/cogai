package defpackage;
/* compiled from: PG */
/* renamed from: fcm  reason: default package */
/* loaded from: classes.dex */
public final class fcm extends afp {
    @Override // defpackage.afp
    protected final String a() {
        return "DELETE FROM `echo_events` WHERE `event_id` = ?";
    }

    @Override // defpackage.afp
    public final /* synthetic */ void b(ajk ajkVar, Object obj) {
        ajkVar.g(1, ((fcs) obj).a);
    }
}
