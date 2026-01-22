package defpackage;
/* compiled from: PG */
/* renamed from: eue  reason: default package */
/* loaded from: classes.dex */
public final class eue extends afp {
    @Override // defpackage.afp
    protected final String a() {
        return "DELETE FROM `echo_notification_event` WHERE `echo_notification_event_id` = ?";
    }

    @Override // defpackage.afp
    public final /* synthetic */ void b(ajk ajkVar, Object obj) {
        Integer num = ((euk) obj).a;
        if (num == null) {
            ajkVar.h(1);
        } else {
            ajkVar.g(1, num.intValue());
        }
    }
}
