package defpackage;
/* compiled from: PG */
/* renamed from: eto  reason: default package */
/* loaded from: classes.dex */
public final class eto extends afp {
    @Override // defpackage.afp
    protected final String a() {
        return "DELETE FROM `fa_score_p_query` WHERE `fa_score_p_query_id` = ?";
    }

    @Override // defpackage.afp
    public final /* synthetic */ void b(ajk ajkVar, Object obj) {
        Integer num = ((ets) obj).a;
        if (num == null) {
            ajkVar.h(1);
        } else {
            ajkVar.g(1, num.intValue());
        }
    }
}
