package defpackage;
/* compiled from: PG */
/* renamed from: etv  reason: default package */
/* loaded from: classes.dex */
public final class etv extends afp {
    @Override // defpackage.afp
    protected final String a() {
        return "DELETE FROM `echo_in_app_interaction_event` WHERE `echo_in_app_interaction_event_id` = ?";
    }

    @Override // defpackage.afp
    public final /* synthetic */ void b(ajk ajkVar, Object obj) {
        ajkVar.g(1, ((etz) obj).a);
    }
}
