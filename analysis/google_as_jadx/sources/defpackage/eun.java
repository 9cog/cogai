package defpackage;
/* compiled from: PG */
/* renamed from: eun  reason: default package */
/* loaded from: classes.dex */
public final class eun extends afp {
    @Override // defpackage.afp
    protected final String a() {
        return "DELETE FROM `pnb_aggregation_event` WHERE `pnb_aggregation_event_id` = ?";
    }

    @Override // defpackage.afp
    public final /* synthetic */ void b(ajk ajkVar, Object obj) {
        Integer num = ((eur) obj).a;
        if (num == null) {
            ajkVar.h(1);
        } else {
            ajkVar.g(1, num.intValue());
        }
    }
}
