package defpackage;
/* compiled from: PG */
/* renamed from: eth  reason: default package */
/* loaded from: classes.dex */
public final class eth extends afp {
    @Override // defpackage.afp
    protected final String a() {
        return "DELETE FROM `fa_score_p_corpus` WHERE `fa_score_p_corpus_id` = ?";
    }

    @Override // defpackage.afp
    public final /* synthetic */ void b(ajk ajkVar, Object obj) {
        Integer num = ((etl) obj).a;
        if (num == null) {
            ajkVar.h(1);
        } else {
            ajkVar.g(1, num.intValue());
        }
    }
}
