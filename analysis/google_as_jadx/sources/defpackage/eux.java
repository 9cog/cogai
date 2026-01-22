package defpackage;
/* compiled from: PG */
/* renamed from: eux  reason: default package */
/* loaded from: classes.dex */
public final class eux extends afp {
    @Override // defpackage.afp
    protected final String a() {
        return "DELETE FROM `echo_search_event` WHERE `echo_search_event_id` = ?";
    }

    @Override // defpackage.afp
    public final /* synthetic */ void b(ajk ajkVar, Object obj) {
        Integer num = ((evb) obj).a;
        if (num == null) {
            ajkVar.h(1);
        } else {
            ajkVar.g(1, num.intValue());
        }
    }
}
